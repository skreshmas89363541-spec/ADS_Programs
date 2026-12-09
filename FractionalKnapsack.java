
import java.util.Scanner;
import java.util.Arrays;

class FractionalKnapsack {

    static class Item {
        int weight, profit;
        double ratio;

        Item(int weight, int profit) {
            this.weight = weight;
            this.profit = profit;
            this.ratio = (double) profit / weight;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter weight of item " + (i + 1) + ": ");
            int weight = sc.nextInt();

            System.out.print("Enter profit of item " + (i + 1) + ": ");
            int profit = sc.nextInt();

            if (weight <= 0 || profit < 0) {
                System.out.println("Invalid input.");
                sc.close();
                return;
            }

            items[i] = new Item(weight, profit);
        }

        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();

        if (capacity < 0) {
            System.out.println("Invalid capacity.");
            sc.close();
            return;
        }

        // Sort by decreasing profit/weight ratio
        Arrays.sort(items, (a, b) ->
            Double.compare(b.ratio, a.ratio)
        );

        double totalProfit = 0;

        for (int i = 0; i < n; i++) {

            if (capacity == 0)
                break;

            if (items[i].weight <= capacity) {

                capacity -= items[i].weight;
                totalProfit += items[i].profit;

            } else {

                totalProfit += items[i].ratio * capacity;
                capacity = 0;
            }
        }

        System.out.printf(
            "Maximum Profit: %.2f%n", totalProfit
        );

        sc.close();
    }
}
