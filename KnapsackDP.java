
import java.util.Scanner;

class KnapsackDP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        if (n < 0 || capacity < 0) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }

        int weight[] = new int[n];
        int profit[] = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter weight of item " + (i + 1) + ": ");
            weight[i] = sc.nextInt();

            System.out.print("Enter profit of item " + (i + 1) + ": ");
            profit[i] = sc.nextInt();

            if (weight[i] <= 0 || profit[i] < 0) {
                System.out.println("Invalid item details.");
                sc.close();
                return;
            }
        }

        int dp[][] = new int[n + 1][capacity + 1];

        // Dynamic Programming
        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= capacity; w++) {

                if (weight[i - 1] <= w) {

                    dp[i][w] = Math.max(
                        profit[i - 1] +
                        dp[i - 1][w - weight[i - 1]],

                        dp[i - 1][w]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("\nMaximum Profit: " +
                           dp[n][capacity]);

        System.out.println("Selected Items:");

        int w = capacity;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println("Item " + i);

                w = w - weight[i - 1];
            }
        }

        sc.close();
    }
}
