package org.example;

// Random Microservice Generator. Designed to create complex synthetic microservice systems to test MJUniter.
//      Can also generate monolith versions of the system for testing purposes.

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DirectedAcyclicGraph;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class RMGenerator {

    public static void main(String[] args) {
        int numberServices = 10;
        double interactionRate = 0.7; // Adjust this probability as needed
        String architecture = "MICRO"; // or "MONO"
        String structure = "RANDOM"; // or "SEQUENTIAL"
        if (args.length >= 3) {
            numberServices = Integer.valueOf(args[0]);
            interactionRate = Double.valueOf(args[1]);
            architecture = args[2];
        }
        if (args.length == 4) {
            structure = args[3];
        }
        String outputDirectory = "./rmgenout-" + numberServices + "-" + interactionRate;

        deleteDirectory(new File(outputDirectory));

        GraphGenerator gg = new GraphGenerator(numberServices, interactionRate);
        DirectedAcyclicGraph<GraphGenerator.ServiceVertex, DefaultEdge> dag;
        if (structure.equals("RANDOM")) {
            dag = gg.generate();
        }
        else if (structure.equals("SEQUENTIAL")){
            dag = gg.generateSequential();
        }
        else {
            System.err.println("INVALID STRUCTURE PATTERN IN RMGENERATOR");
            return;
        }
        

        switch (architecture){
            case "MONO":
                MonoFileGenerator monoGen = new MonoFileGenerator(outputDirectory, dag);
                monoGen.generateAllFiles();
                break;
            case "MICRO":
                MicroFileGenerator microGen = new MicroFileGenerator(outputDirectory, dag);
                microGen.generateAllFiles();
                break;
        }
        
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