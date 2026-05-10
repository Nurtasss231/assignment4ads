// Task 5

import java.util.*;

class Node implements Comparable<Node> {

    String city;

    int distance;

    public Node(String city, int distance) {

        this.city = city;

        this.distance = distance;
    }

    @Override
    public int compareTo(Node other) {

        return this.distance - other.distance;
    }
}

public class DijkstraAlgorithm {

    private Map<String, List<Node>> graph;

    public DijkstraAlgorithm() {

        graph = new HashMap<>();

        graph.put("Edinburgh", Arrays.asList(
                new Node("Glasgow", 70),
                new Node("Stirling", 50),
                new Node("Perth", 100)
        ));

        graph.put("Glasgow", Arrays.asList(
                new Node("Edinburgh", 70),
                new Node("Stirling", 50)
        ));

        graph.put("Stirling", Arrays.asList(
                new Node("Glasgow", 50),
                new Node("Edinburgh", 50),
                new Node("Perth", 40)
        ));

        graph.put("Perth", Arrays.asList(
                new Node("Stirling", 40),
                new Node("Edinburgh", 100),
                new Node("Dundee", 60)
        ));

        graph.put("Dundee", Arrays.asList(
                new Node("Perth", 60)
        ));
    }

    // DIJKSTRA

    public void dijkstra(String start) {

        Map<String, Integer> distances = new HashMap<>();

        Map<String, String> previous = new HashMap<>();

        for (String city : graph.keySet()) {

            distances.put(city, Integer.MAX_VALUE);
        }

        distances.put(start, 0);

        PriorityQueue<Node> pq = new PriorityQueue<>();

        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Node neighbor : graph.get(current.city)) {

                int newDistance =
                        distances.get(current.city)
                                + neighbor.distance;

                if (newDistance < distances.get(neighbor.city)) {

                    distances.put(neighbor.city, newDistance);

                    previous.put(neighbor.city, current.city);

                    pq.add(new Node(neighbor.city, newDistance));
                }
            }
        }

        System.out.println(
                "Shortest Distance to Dundee: "
                        + distances.get("Dundee")
        );

        List<String> path = new ArrayList<>();

        String current = "Dundee";

        while (current != null) {

            path.add(current);

            current = previous.get(current);
        }

        Collections.reverse(path);

        System.out.println("Shortest Path:");

        System.out.println(String.join(" -> ", path));
    }

    // MAIN

    public static void main(String[] args) {

        DijkstraAlgorithm graph = new DijkstraAlgorithm();

        graph.dijkstra("Edinburgh");
    }
}