
import java.util.Scanner;

class KnapsackBacktracking {

    int n, capacity;
    int[] weight, profit;
    int[] current, best;
    int maxProfit = 0;

    void solve(int index, int currentWeight,
               int currentProfit) {

        if (currentWeight > capacity)
            return;

        if (currentProfit > maxProfit) {
            maxProfit = currentProfit;

            for (int i = 0; i < n; i++)
                best[i] = current[i];
        }

        if (index == n)
            return;

        // Include current item
        current[index] = 1;

        solve(index + 1,
              currentWeight + weight[index],
              currentProfit + profit[index]);

        // Exclude current item
        current[index] = 0;

        solve(index + 1,
              currentWeight,
              currentProfit);
    }

    void display() {

        System.out.println("Selected Items:");

        for (int i = 0; i < n; i++) {
            if (best[i] == 1) {
                System.out.println(
                    "Item " + (i + 1) +
                    " Weight: " + weight[i] +
                    " Profit: " + profit[i]
                );
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        KnapsackBacktracking obj =
            new KnapsackBacktracking();

        System.out.print("Enter number of items: ");
        obj.n = sc.nextInt();

        if (obj.n <= 0) {
            System.out.println("Invalid number of items.");
            sc.close();
            return;
        }

        obj.weight = new int[obj.n];
        obj.profit = new int[obj.n];
        obj.current = new int[obj.n];
        obj.best = new int[obj.n];

        System.out.println("Enter weights:");

        for (int i = 0; i < obj.n; i++) {
            obj.weight[i] = sc.nextInt();

            if (obj.weight[i] <= 0) {
                System.out.println("Invalid weight.");
                sc.close();
                return;
            }
        }

        System.out.println("Enter profits:");

        for (int i = 0; i < obj.n; i++) {
            obj.profit[i] = sc.nextInt();

            if (obj.profit[i] < 0) {
                System.out.println("Invalid profit.");
                sc.close();
                return;
            }
        }

        System.out.print("Enter knapsack capacity: ");
        obj.capacity = sc.nextInt();

        if (obj.capacity < 0) {
            System.out.println("Invalid capacity.");
            sc.close();
            return;
        }

        obj.solve(0, 0, 0);

        obj.display();

        sc.close();
    }
}
