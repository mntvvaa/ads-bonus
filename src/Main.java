import java.util.Arrays;
import java.util.LinkedList;

class Edge {

    int destination;
    int weight;

    public Edge(int destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}

class Graph {

    int vertices;
    LinkedList<Edge>[] adjList;

    public Graph(int vertices) {

        this.vertices = vertices;

        adjList = new LinkedList[vertices];

        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int source, int destination, int weight) {

        adjList[source].add(new Edge(destination, weight));
        adjList[destination].add(new Edge(source, weight));
    }

    public void dijkstra(int start) {

        int[] distance = new int[vertices];
        boolean[] visited = new boolean[vertices];

        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[start] = 0;

        for (int i = 0; i < vertices - 1; i++) {

            int min = Integer.MAX_VALUE;
            int currentVertex = -1;

            for (int j = 0; j < vertices; j++) {

                if (!visited[j] && distance[j] < min) {
                    min = distance[j];
                    currentVertex = j;
                }
            }

            visited[currentVertex] = true;

            for (Edge edge : adjList[currentVertex]) {

                int neighbor = edge.destination;
                int weight = edge.weight;

                if (!visited[neighbor]
                        && distance[currentVertex] != Integer.MAX_VALUE
                        && distance[currentVertex] + weight < distance[neighbor]) {

                    distance[neighbor] =
                            distance[currentVertex] + weight;
                }
            }
        }

        System.out.println("Shortest distances from vertex " + start);

        for (int i = 0; i < vertices; i++) {
            System.out.println(
                    "To vertex " + i + " = " + distance[i]
            );
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph(5);

        graph.addEdge(0, 1, 12);
        graph.addEdge(0, 2, 5);
        graph.addEdge(1, 2, 8);
        graph.addEdge(1, 3, 15);
        graph.addEdge(2, 3, 7);
        graph.addEdge(2, 4, 20);
        graph.addEdge(3, 4, 4);

        graph.dijkstra(0);
    }
}