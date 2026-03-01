package org.example;

import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DirectedAcyclicGraph;


public class GraphGenerator {
    private int numVertices;
    private double edgeProbability;

    private DirectedAcyclicGraph<ServiceVertex, DefaultEdge> dag = new DirectedAcyclicGraph<>(DefaultEdge.class);


    public GraphGenerator(int numVertices, double edgeProbability) {
        this.numVertices = numVertices;
        this.edgeProbability = edgeProbability;
    }


    public static class ServiceVertex {
        String serviceName;
        int serviceNumber;
        String serviceCapName;

        public ServiceVertex(String serviceName, int serviceNumber) {
            this.serviceName = serviceName;
            this.serviceNumber = serviceNumber;
            this.serviceCapName = Character.toUpperCase(serviceName.charAt(0)) + serviceName.substring(1);
        }
    }

    //generate a sequential graph where numVertices are basically put into a link list
    public DirectedAcyclicGraph<ServiceVertex, DefaultEdge> generateSequential() {
        // Add vertices
        ServiceVertex previousVertex = null;
        ServiceVertex currentVertex;
        for (int i = 0; i < numVertices; i++){
            currentVertex = new ServiceVertex("service" + i, i);
            dag.addVertex(currentVertex);
            if (previousVertex!=null) dag.addEdge(previousVertex, currentVertex);
            previousVertex = currentVertex;
        }
        return dag;
    }

    public DirectedAcyclicGraph<ServiceVertex, DefaultEdge> generate() {
        // Add vertices
        for (int i = 0; i < numVertices; i++){
            dag.addVertex(new ServiceVertex("service" + i, i));
        }

        // Add random edges while ensuring acyclicity
        for (ServiceVertex source : dag.vertexSet()) {
            for (ServiceVertex target : dag.vertexSet()) {
                if (!source.equals(target) && Math.random() <= edgeProbability) {
                    // Try to add this edge if it does not create a cycle
                    try {
                        dag.addEdge(source, target);
                    } 
                    catch (IllegalArgumentException e) {
                        //This is perfectly fine, just means that this edge would have created a cycle
                    }
                    
                }
            }
        }
        return dag;
    }
}