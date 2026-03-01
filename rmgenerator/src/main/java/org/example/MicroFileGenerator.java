package org.example;

import java.util.Set;
import java.util.HashSet;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.Files;
import java.io.PrintWriter;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DirectedAcyclicGraph;

public class MicroFileGenerator {
    protected String outputDirectory;
    DirectedAcyclicGraph<GraphGenerator.ServiceVertex, DefaultEdge> dag;

    public MicroFileGenerator(String outputDirectory, DirectedAcyclicGraph<GraphGenerator.ServiceVertex, DefaultEdge> dag) {
        this.outputDirectory = outputDirectory;
        this.dag = dag;
    }

    public void generateAllFiles() {
        //generate the folder everything goes in
        Path dirPath = Paths.get("./" + outputDirectory);
        dirPath.toFile().mkdirs();

        //first generate the docker-compose.yml and parent pom.xml files
        generateDockerCompose(dirPath);
        generateParentPom(dirPath);

        //generate each service
        generateServiceFiles(dirPath);

        //possibly generate a bash script to run all the services and make sure they work, could use curl maybe
        writePowerShellScript();
    }

    private void generateParentPom(Path dirPath) {
        StringBuilder sourceCode = new StringBuilder();
        sourceCode.append("""
        <project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
                xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
            <modelVersion>4.0.0</modelVersion>
        
            <parent>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-starter-parent</artifactId>
                <version>3.2.5</version>
                <relativePath/> <!-- lookup parent from repository -->
            </parent>
        
            <groupId>rmgenout</groupId>
            <artifactId>rmgenout</artifactId>
            <version>1.0</version>
            <packaging>pom</packaging>

            <modules>
                """);
        for (GraphGenerator.ServiceVertex vertex : dag.vertexSet()) {
            sourceCode.append("        <module>" + vertex.serviceName + "</module>\n");
        }
        sourceCode.append("""
            </modules>

            <properties>
                <java.version>17</java.version>
            </properties>
            <dependencies>
                <dependency>
                    <groupId>org.springframework.boot</groupId>
                    <artifactId>spring-boot-starter-web</artifactId>
                </dependency>
        
                <dependency>
                    <groupId>org.springframework.boot</groupId>
                    <artifactId>spring-boot-starter-test</artifactId>
                    <scope>test</scope>
                </dependency>
        
                <dependency>
                    <groupId>org.springframework.boot</groupId>
                    <artifactId>spring-boot-starter-webflux</artifactId>
                </dependency>
            </dependencies>
        
            <build>
                <plugins>
                    <plugin>
                        <groupId>org.springframework.boot</groupId>
                        <artifactId>spring-boot-maven-plugin</artifactId>
                    </plugin>
                </plugins>
            </build>
        
        </project>
        """);

        //write it out
        String code =  sourceCode.toString();
        Path pomPath = dirPath.resolve("pom.xml");
        File file = pomPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void generateDockerCompose(Path dirPath) {
        StringBuilder sourceCode = new StringBuilder();
        sourceCode.append("services:\n");
        for (GraphGenerator.ServiceVertex vertex : dag.vertexSet()) {
            sourceCode.append("    " + vertex.serviceName + ":\n");
            sourceCode.append("        build: ./" + vertex.serviceName + "\n");
            sourceCode.append("        container_name: " + vertex.serviceName + "\n");
            int port = vertex.serviceNumber + 8080;
            sourceCode.append("        ports:\n");
            sourceCode.append("        - " + port + ":" + port + "\n");
            sourceCode.append("        networks:\n");
            sourceCode.append("        - spring-boot-network\n\n");
        }
        sourceCode.append("""
        networks:
            spring-boot-network:
                driver: bridge
                """);

        //write it out
        String code =  sourceCode.toString();
        Path pomPath = dirPath.resolve("docker-compose.yml");
        File file = pomPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void writePowerShellScript(){        
        try {
            // Create a PowerShell script file
            String scriptFileName = outputDirectory + "/testServices.ps1";
            PrintWriter writer = new PrintWriter(scriptFileName);

            // Write script content to start each application in a numbered directory
            for (GraphGenerator.ServiceVertex vertex : dag.vertexSet()) {
                writer.println("cd \"./Service" + vertex.serviceNumber + "\"");
                writer.println("Start-Process -FilePath \"cmd\" -ArgumentList \"/c mvn spring-boot:run\" -NoNewWindow");
                writer.println("cd ..");
            }

            writer.println("# Start-Sleep -Seconds " + 2* dag.vertexSet().size());
            writer.println("# Measure-Command{(Invoke-WebRequest -Uri http://localhost:8080/Service0/names -Method Get -UseBasicParsing).Content > test.txt}");

            // Close all running java applications
            writer.println("# Stop-Process -Name java -Force");

            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void generateServiceFiles(Path dirPath) {
        for (GraphGenerator.ServiceVertex vertex : dag.vertexSet()) {
            //get dependencies
            Set<GraphGenerator.ServiceVertex> dependencies = new HashSet<GraphGenerator.ServiceVertex>();
            for (DefaultEdge edge : dag.outgoingEdgesOf(vertex))
                dependencies.add(dag.getEdgeTarget(edge));

            //setup maven project file structure
            Path servPath = dirPath.resolve(vertex.serviceName);
            Path packagePath = servPath.resolve("src/main/java/rmgenout");
            packagePath.toFile().mkdirs();
            Path resourcePath = servPath.resolve("src/main/resources");
            resourcePath.toFile().mkdirs();

            //setup pom.xml and Dockerfile for current service
            generatePom(servPath, vertex.serviceName);
            generateDockerfile(servPath, vertex.serviceName, vertex.serviceNumber);

            //add main class @SpringBootApplication
            try(InputStream fis = MonoFileGenerator.class.getClassLoader().getResourceAsStream("micro/MainApplication.java");) {
                Path outputPath = packagePath.resolve("MainApplication.java");
                Files.copy(fis, outputPath, StandardCopyOption.REPLACE_EXISTING);
            }
            catch(IOException e) {
                System.out.println("ERROR: " + e.getMessage());
            }

            //Add controller class
            generateController(packagePath, vertex.serviceName, vertex.serviceCapName, dependencies);

            //add client interfaces and client config classes
            for (GraphGenerator.ServiceVertex dependency: dependencies){
                generateClient(packagePath, dependency);
                generateClientConfig(packagePath, dependency);
            }

            //generate application.properties file
            Path propPath = resourcePath.resolve("application.properties");
            String propText = "server.port = " + (8080+vertex.serviceNumber);
            try {
                Files.write(propPath, propText.getBytes());
            }
            catch(IOException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    private void generateController(Path packagePath, String serviceName, String serviceCapName, Set<GraphGenerator.ServiceVertex> dependencies) {
        StringBuilder sourceCode = new StringBuilder();
        sourceCode.append("""
            package rmgenout;

            import org.springframework.beans.factory.annotation.Autowired;
            import org.springframework.web.bind.annotation.RestController;
            import org.springframework.web.bind.annotation.GetMapping;
            import org.springframework.web.client.RestClient;
            import java.util.ArrayList;
            import java.util.List;

            @RestController
            public class  """);
            
        sourceCode.append(" " + serviceCapName + "Controller {\n\n");

        for (GraphGenerator.ServiceVertex dependency : dependencies){
            sourceCode.append("    @Autowired\n");
            sourceCode.append("    private " + dependency.serviceCapName + "Client service" + dependency.serviceNumber + "Client;\n");
        }

        sourceCode.append("\n    public " + serviceCapName + "Controller(){}\n\n");
        sourceCode.append("    @GetMapping(\"" + serviceName + "/names\")\n");
        sourceCode.append(""" 
            public String names() {
                RestClient restClient = RestClient.create();

                List<String> names = new ArrayList<String>();

        """);


        for (GraphGenerator.ServiceVertex dependency : dependencies) {
            sourceCode.append("        names.add(service" + dependency.serviceNumber + "Client.getNames()); \n");
        }

        sourceCode.append("""
                    names.add(this.getClass().getSimpleName());
                    return names.toString();
                }
            }
            """
        );

        //write it out
        String code =  sourceCode.toString();
        Path javaPath = packagePath.resolve(serviceCapName + "Controller.java");
        File file = javaPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void generateDockerfile(Path servPath, String serviceName, int serviceNumber) {
        StringBuilder sourceCode = new StringBuilder();
        sourceCode.append("FROM eclipse-temurin:17-jdk-alpine\n");
        sourceCode.append("WORKDIR /app\n");
        sourceCode.append("COPY target/rmgenout-"+ serviceName + "-1.0.jar /app/" + serviceName + ".jar\n");
        sourceCode.append("EXPOSE " + (8080 + serviceNumber) + "\n");
        sourceCode.append("ENTRYPOINT [\"java\", \"-jar\", \"" + serviceName + ".jar\"]\n");

        //write it out
        String code =  sourceCode.toString();
        Path pomPath = servPath.resolve("Dockerfile");
        File file = pomPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void generatePom(Path servPath, String serviceName) {
        
        StringBuilder sourceCode = new StringBuilder();
        sourceCode.append("""
        <?xml version="1.0" encoding="UTF-8"?>
        <project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
            xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
            <modelVersion>4.0.0</modelVersion>
        
            <parent>
                <groupId>rmgenout</groupId>
                <artifactId>rmgenout</artifactId>
                <version>1.0</version>
                </parent>
        
            <groupId>rmgenout</groupId>
            <artifactId>rmgenout-""" + serviceName + """
        </artifactId>
            <version>1.0</version>
            <packaging>jar</packaging>
        </project>
        """);

        //write it out
        String code =  sourceCode.toString();
        Path pomPath = servPath.resolve("pom.xml");
        File file = pomPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void generateClient(Path packagePath, GraphGenerator.ServiceVertex dependency){
        StringBuilder sourceCode = new StringBuilder();

        sourceCode.append("""
            package rmgenout;

            import org.springframework.web.service.annotation.GetExchange;
            import org.springframework.web.service.annotation.HttpExchange;

            @HttpExchange
            public interface """ + " " + dependency.serviceCapName + """
                Client {
                
                @GetExchange("/""" + dependency.serviceName + """
        /names")
                String getNames();
            }
        """);

        //write it out
        String code =  sourceCode.toString();
        Path javaPath = packagePath.resolve(dependency.serviceCapName + "Client.java");
        File file = javaPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private void generateClientConfig(Path packagePath, GraphGenerator.ServiceVertex dependency){
        StringBuilder sourceCode = new StringBuilder();
        
        sourceCode.append("""
            package rmgenout;

            import com.fasterxml.jackson.databind.ObjectMapper;
            import org.springframework.context.annotation.Bean;
            import org.springframework.context.annotation.Configuration;
            import org.springframework.web.reactive.function.client.WebClient;
            import org.springframework.web.reactive.function.client.support.WebClientAdapter;
            import org.springframework.web.service.invoker.HttpServiceProxyFactory;
            import org.springframework.beans.factory.annotation.Qualifier;
            
            @Configuration
            public class """ + " " + dependency.serviceCapName + """
            Config {
                
                @Bean(value = " """ + dependency.serviceNumber +  """
            ")
                public WebClient service""" + dependency.serviceNumber + """
            WebClient() {
                    return WebClient.builder()
                        .baseUrl("http://""" + dependency.serviceName + ":" + (8080+dependency.serviceNumber) + """
            /")
                        .build();
                }
            
                @Bean
                public """ + " " + dependency.serviceCapName + """
            Client service""" + dependency.serviceNumber + "Client" + """
            (@Qualifier(" """ + dependency.serviceNumber + """
            ") WebClient webClient) {
                    HttpServiceProxyFactory httpServiceProxyFactory =
                        HttpServiceProxyFactory
                        .builder(WebClientAdapter.forClient(service""" + dependency.serviceNumber + """
            WebClient()))
                        .build();
                    return httpServiceProxyFactory.createClient(""" + dependency.serviceCapName + """
            Client.class);
                }
            }
            
            
                """);

        //write it out
        String code =  sourceCode.toString();
        Path javaPath = packagePath.resolve(dependency.serviceCapName + "Config.java");
        File file = javaPath.toFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
