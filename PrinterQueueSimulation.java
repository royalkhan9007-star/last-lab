package task5;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PrinterQueueSimulation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> printerQueue = new LinkedList<>();

        while (true) {
            System.out.println("\n--- Printer Queue Menu ---");
            System.out.println("1. Add Print Job");
            System.out.println("2. Process (Print) Job");
            System.out.println("3. View Next Job");
            System.out.println("4. Display All Jobs");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter job name (e.g., Report.pdf): ");
                    String job = sc.nextLine();
                    printerQueue.add(job);
                    System.out.println("Job added: " + job);
                    displayQueue(printerQueue);
                    break;

                case 2:
                    if (printerQueue.isEmpty()) {
                        System.out.println("No jobs in the queue!");
                    } else {
                        String processed = printerQueue.remove();
                        System.out.println("Processing job: " + processed);
                        displayQueue(printerQueue);
                    }
                    break;

                case 3:
                    if (printerQueue.isEmpty()) {
                        System.out.println("No jobs in the queue!");
                    } else {
                        System.out.println("Next job to print: " + printerQueue.peek());
                    }
                    break;

                case 4:
                    displayQueue(printerQueue);
                    break;

                case 5:
                    System.out.println("Exiting Printer Queue Simulation. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }

    // Helper function to display queue
    public static void displayQueue(Queue<String> queue) {
        if (queue.isEmpty()) {
            System.out.println("Printer queue is empty.");
        } else {
            System.out.println("Current Printer Queue: " + queue);
        }
    }
}

