
import java.util.*;

class KnapsackBranchBound {

    static class Item {
        int weight, profit, index;

        Item(int w, int p, int i) {
            weight = w;
            profit = p;
            index = i;
        }
    }

    static class Node {
        int level, weight, profit;
        double bound;
        boolean[] selected;

        Node(int level, int weight, int profit,
             boolean[] selected) {
            this.level = level;
            this.weight = weight;
            this.profit = profit;
            this.selected = selected;
        }
    }

    static int n, capacity;
    static Item[] items;

    static double calculateBound(Node node) {

        if (node.weight >= capacity)
            return node.weight == capacity ?
                node.profit : 0;

        double bound = node.profit;
        int totalWeight = node.weight;
        int j = node.level + 1;

        while (j < n &&
               totalWeight + items[j].weight <= capacity) {

            totalWeight += items[j].weight;
            bound += items[j].profit;
            j++;
        }

        if (j < n) {
            bound += (capacity - totalWeight) *
                (double) items[j].profit /
                items[j].weight;
        }

        return bound;
    }

    static void solve() {

        PriorityQueue<Node> queue =
            new PriorityQueue<>(
                (a, b) -> Double.compare(b.bound, a.bound)
            );

        Node root = new Node(
            -1, 0, 0, new boolean[n]
        );

        root.bound = calculateBound(root);
        queue.add(root);

        int maxProfit = 0;
        boolean[] bestSelection = new boolean[n];

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.bound <= maxProfit)
                continue;

            int next = current.level + 1;

            if (next >= n)
                continue;

            // Include next item
            int newWeight =
                current.weight + items[next].weight;

            int newProfit =
                current.profit + items[next].profit;

            if (newWeight <= capacity) {

                boolean[] included =
                    current.selected.clone();

                included[next] = true;

                Node includeNode = new Node(
                    next, newWeight, newProfit, included
                );

                if (newProfit > maxProfit) {
                    maxProfit = newProfit;
                    bestSelection = included.clone();
                }

                includeNode.bound =
                    calculateBound(includeNode);

                if (includeNode.bound > maxProfit)
                    queue.add(includeNode);
            }

            // Exclude next item
            Node excludeNode = new Node(
                next,
                current.weight,
                current.profit,
                current.selected.clone()
            );

            excludeNode.bound =
                calculateBound(excludeNode);

            if (excludeNode.bound > maxProfit)
                queue.add(excludeNode);
        }

        System.out.println("Selected Items:");

        for (int i = 0; i < n; i++) {
            if (bestSelection[i]) {
                System.out.println(
                    "Item " + (items[i].index + 1)
                );
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of items.");
            sc.close();
            return;
        }

        items = new Item[n];

        int[] weights = new int[n];
        int[] profits = new int[n];

        System.out.println("Enter weights:");

        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();

            if (weights[i] <= 0) {
                System.out.println("Invalid weight.");
                sc.close();
                return;
            }
        }

        System.out.println("Enter profits:");

        for (int i = 0; i < n; i++) {
            profits[i] = sc.nextInt();

            if (profits[i] < 0) {
                System.out.println("Invalid profit.");
                sc.close();
                return;
            }
        }

        System.out.print("Enter capacity: ");
        capacity = sc.nextInt();

        if (capacity < 0) {
            System.out.println("Invalid capacity.");
            sc.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            items[i] = new Item(
                weights[i], profits[i], i
            );
        }

        Arrays.sort(items, (a, b) ->
            Double.compare(
                (double) b.profit / b.weight,
                (double) a.profit / a.weight
            )
        );

        solve();

        sc.close();
    }
}
