package org.example;

import java.util.Set;
import java.util.HashSet;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.Scanner;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DirectedAcyclicGraph;

public class MonoFileGenerator {
    protected String outputDirectory;
    DirectedAcyclicGraph<GraphGenerator.ServiceVertex, DefaultEdge> dag;

    public MonoFileGenerator(String outputDirectory, DirectedAcyclicGraph<GraphGenerator.ServiceVertex, DefaultEdge> dag) {
        this.outputDirectory = outputDirectory;
        this.dag = dag;
    }

    public void generateServiceFiles() {
        for (GraphGenerator.ServiceVertex vertex : dag.vertexSet()) {
            Set<GraphGenerator.ServiceVertex> dependencies = new HashSet<GraphGenerator.ServiceVertex>();
            for (DefaultEdge edge : dag.outgoingEdgesOf(vertex))
                dependencies.add(dag.getEdgeTarget(edge));

            generateServiceFile(vertex.serviceName, dependencies);
        }
    }

    public void generateAllFiles() {
        String packageName = "rmgen";

        //generate output directory and maven structure
        new File("./" + outputDirectory + "/src/main/java/" + packageName).mkdirs();

        //add maven pom.xml file
        try(InputStream fis = MonoFileGenerator.class.getClassLoader().getResourceAsStream("mono/pom.xml");) {
            Path outputPath = Paths.get("./" + outputDirectory + "/pom.xml");
            System.out.println(outputPath.toAbsolutePath());
            Files.copy(fis, outputPath, StandardCopyOption.REPLACE_EXISTING);
        }
        catch(IOException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        //add Main.java file
        try(InputStream fis = MonoFileGenerator.class.getClassLoader().getResourceAsStream("mono/Main.java");) {
            Path outputPath = Paths.get("./" + outputDirectory + "/src/main/java/rmgen/Main.java");
            Files.copy(fis, outputPath, StandardCopyOption.REPLACE_EXISTING);
        }
        catch(IOException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        //generate service files
        generateServiceFiles();
    }

    public void generateServiceFile(String serviceName, Set<GraphGenerator.ServiceVertex> dependencies) {
        String javaCode = generateJavaSource(serviceName, dependencies);
        
        try {
            writeToFile(javaCode, ".java", serviceName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected void writeToFile(String code, String extension, String serviceName) throws IOException {        
        String directory = "./" + outputDirectory + "/src/main/java/rmgen";
        File file = new File(directory, serviceName + extension);
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(code);
            System.out.println("wrote to disk " + file);
        }
    }

    public String generateJavaSource(String serviceName, Set<GraphGenerator.ServiceVertex> dependencies) {
        StringBuilder sourceCode = new StringBuilder();
        sourceCode.append("package " + "rmgen" + ";\n");
        sourceCode.append("""

            import java.util.ArrayList;
            import java.util.List;

                """);
        
        sourceCode.append("public class ").append(serviceName).append(" {\n\n");
        // Generate constructor with calls to dependent classes
        sourceCode.append("\tpublic ").append(serviceName).append("() {}\n\n");

        sourceCode.append("""
                public String callee() {
                    List<String> names = new ArrayList<String>();
                            
            """);

        for (GraphGenerator.ServiceVertex dependency : dependencies) {
            String callee = dependency.serviceName;
            String objName = "obj" + dependency.serviceNumber;
            sourceCode.append("\t\t" + callee + " " + objName + " =  new ").append(callee).append("();\n");
            sourceCode.append("\t\t" + "names.add(" + objName + ".callee());\n");
        }

        sourceCode.append("\t\tnames.add(\"" + serviceName + "\");\n");
        sourceCode.append("\t\treturn names.toString();\n\t}\n");
        
        sourceCode.append("}\n");
        return sourceCode.toString();
    }
}
