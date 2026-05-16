public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph = new WeightedGraph<>(false);

        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 2);
        graph.addEdge("B", "D", 1);
        graph.addEdge("C", "D", 7);
        graph.addEdge("C", "E", 3);
        graph.addEdge("D", "E", 1);

        Vertex<String> start = graph.getVertex("A");

        System.out.println("BFS:");

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(start);

        for (Vertex<String> vertex : bfs.getVisited()) {
            System.out.println(vertex);
        }

        System.out.println("\nDijkstra:");

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(start);

        for (Vertex<String> vertex :
                dijkstra.getDistances().keySet()) {

            System.out.println(
                    "Distance from A to "
                            + vertex
                            + " = "
                            + dijkstra.getDistance(vertex)
            );
        }
    }
}