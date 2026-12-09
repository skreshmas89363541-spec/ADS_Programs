
import java.util.Scanner;

class FloydWarshall {

    static final int INF = 99999;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of vertices.");
            sc.close();
            return;
        }

        int graph[][] = new int[n][n];

        System.out.println("Enter adjacency matrix:");
        System.out.println("Enter 99999 for no edge.");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        // Floyd-Warshall algorithm
        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (graph[i][k] != INF &&
                        graph[k][j] != INF) {

                        graph[i][j] = Math.min(
                            graph[i][j],
                            graph[i][k] + graph[k][j]
                        );
                    }
                }
            }
        }

        System.out.println("\nShortest Distance Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (graph[i][j] == INF)
                    System.out.print("INF\t");
                else
                    System.out.print(graph[i][j] + "\t");
            }

            System.out.println();
        }

        // Detect negative cycles
        for (int i = 0; i < n; i++) {
            if (graph[i][i] < 0) {
                System.out.println(
                    "Graph contains a negative weight cycle."
                );
                sc.close();
                return;
            }
        }

        sc.close();
    }
}
