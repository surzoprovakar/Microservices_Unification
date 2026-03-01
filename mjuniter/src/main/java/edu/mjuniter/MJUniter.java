package edu.mjuniter;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import edu.mjuniter.repositories.NeoRepository;

//options are very simple: mjuniter <properties file location> <output file name>
//must be in this order and output file name can only be used if properties file location is used.

public class MJUniter {

    public static void main(String[] args) {

        System.out.println("Starting MJUniter\n");

        String properties = null;
        String outfile = "../united-monolith";
        if (args.length > 0) properties = args[0];
        if (args.length == 2) outfile = args[1];

        //create united-monolith if its not there and clear it if it is
        new File(outfile + "/src/main/java").mkdirs();
        for (File file : new File(outfile + "/src/main/java").listFiles()) 
            deleteDirectory(file);

        new File(outfile + "-temp").mkdir();
        for (File file : new File(outfile + "-temp").listFiles())
            deleteDirectory(file);

        /*get mjuniter.properties to configure mjuniter*/
        String path;
        String[] serviceNames;
        String[] basePaths = null;
        String[] javaDependencies = {};
        boolean[] basePathsRemoved = null;
        Properties prop = new Properties();

        try {
            InputStream fis;
            if (properties != null) fis = new FileInputStream(args[0]); //can give properties file as argument as well
            else fis = MJUniter.class.getClassLoader().getResourceAsStream("mjuniter.properties");
            prop.load(fis);
            path = prop.getProperty("path").replace('\\', '/'); //main path
            serviceNames = prop.getProperty("microserviceNames").split(","); //service names
            if (prop.getProperty("basePaths") != null){ //base paths from external configuration (ex. gateway service)
                basePaths = prop.getProperty("basePaths").split(",");
            }
            if (prop.getProperty("javaDependencies") != null){ //base paths from external configuration (ex. gateway service)
                javaDependencies = prop.getProperty("javaDependencies").split(",");
            }
            if (prop.getProperty("basePathsRemoved") != null){ //base paths from external configuration (ex. gateway service)
                String[] basePathsRemovedStrings = prop.getProperty("basePathsRemoved").split(",");
                basePathsRemoved = new boolean[basePathsRemovedStrings.length];
                for (int i = 0; i < basePathsRemovedStrings.length; i++) {
                    if (basePathsRemovedStrings[i].equals("true")) basePathsRemoved[i] = true;
                    else basePathsRemoved[i] = false;
                }
            }
            fis.close();
        }
        catch(Exception e) {
            System.out.println("Error loading mjuniter.properties " + e.getMessage());
            return;
        }

        //start connection to the neo4j repository and clear it
        NeoRepository neo = NeoRepository.inst();
        if (neo != null) neo.clearDB();

        //build the modular monolith
        UnitedSystem unitedSystem = new UnitedSystem(path, serviceNames, basePaths, javaDependencies, basePathsRemoved, outfile);
        unitedSystem.analyzeServices();
        unitedSystem.buildMonolith();

        if (neo != null) neo.close(); //close the neo4j connection
    }


    static void deleteDirectory(File dir){
        File[] files = dir.listFiles();
        if (files != null){
            for (File file : files){
                deleteDirectory(file);
            }
        }
        dir.delete();
    }
}
