
import java.util.Scanner;
import java.util.Arrays;

class JobSequencing {

    static class Job {
        int id, deadline, profit;

        Job(int id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of jobs.");
            sc.close();
            return;
        }

        Job[] jobs = new Job[n];

        for (int i = 0; i < n; i++) {

            System.out.println("Enter details of Job " + (i + 1));

            System.out.print("Enter deadline: ");
            int deadline = sc.nextInt();

            System.out.print("Enter profit: ");
            int profit = sc.nextInt();

            if (deadline <= 0 || profit < 0) {
                System.out.println("Invalid job details.");
                sc.close();
                return;
            }

            jobs[i] = new Job(i + 1, deadline, profit);
        }

        // Sort jobs by decreasing profit
        Arrays.sort(jobs, (a, b) ->
            Integer.compare(b.profit, a.profit)
        );

        int maxDeadline = 0;

        for (Job job : jobs) {
            maxDeadline = Math.max(
                maxDeadline, job.deadline
            );
        }

        int[] slots = new int[maxDeadline + 1];

        Arrays.fill(slots, -1);

        int totalProfit = 0;
        int count = 0;

        // Schedule jobs
        for (Job job : jobs) {

            for (int j = Math.min(
                job.deadline, maxDeadline); j >= 1; j--) {

                if (slots[j] == -1) {

                    slots[j] = job.id;
                    totalProfit += job.profit;
                    count++;

                    break;
                }
            }
        }

        System.out.println("\nScheduled Jobs:");

        for (int i = 1; i <= maxDeadline; i++) {

            if (slots[i] != -1) {
                System.out.println(
                    "Slot " + i + " : Job " + slots[i]
                );
            }
        }

        System.out.println("Total Jobs: " + count);
        System.out.println("Maximum Profit: " + totalProfit);

        sc.close();
    }
}
