import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedQueue queue = new LinkedQueue();
        Scanner input = new Scanner(System.in);

        queue.enqueue(new Order(111, "Manal", "cambuulo", 5.00));
        queue.enqueue(new Order(112, "Hana", "checking", 6.00));
        queue.enqueue(new Order(113, "Miski", "chips", 7.00));

        int choice;
        do {
            System.out.println("\n--- Restaurant Order Management System ---");
            System.out.println(" Add Order");
            System.out.println(" Display All Orders");
            System.out.println(" Display First Order");
            System.out.println(" Display Last Order");
            System.out.println(" Process First Order");
            System.out.println(" Count Pending");
            System.out.println(" Remaining Orders");
            System.out.println(" Clear All Orders");
            System.out.println(" Exit");
            System.out.print("Choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Order ID: ");
                int id = input.nextInt();
                input.nextLine();

                System.out.print("Customer Name: ");
                String name = input.nextLine();

                System.out.print("Food Name: ");
                String food = input.nextLine();

                System.out.print("Price: ");
                double price = input.nextDouble();

                queue.enqueue(new Order(id, name, food, price));
                System.out.println("Order added.");

            } else if (choice == 2 || choice == 7) {
                queue.displayAll();

            } else if (choice == 3) {
                if (queue.peekFirst() == null) {
                    System.out.println("No orders.");
                } else {
                    System.out.println(queue.peekFirst());
                }

            } else if (choice == 4) {
                if (queue.peekLast() == null) {
                    System.out.println("No orders.");
                } else {
                    System.out.println(queue.peekLast());
                }

            } else if (choice == 5) {
                Order done = queue.dequeue();
                if (done == null) {
                    System.out.println("No orders.");
                } else {
                    System.out.println("Processed: " + done);
                }

            } else if (choice == 6) {
                System.out.println("Pending orders: " + queue.count());

            } else if (choice == 8) {
                queue.clear();
                System.out.println("All orders cleared.");

            } else if (choice == 0) {
                System.out.println("Goodbye!");

            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        input.close();
    }
}