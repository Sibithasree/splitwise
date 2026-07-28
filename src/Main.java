import java.util.Scanner;

class SplitwiseApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SPLITWISE ===");
        System.out.println("Track shared expenses with friends");
        System.out.println("Ready, more features coming in next lessons!");

        boolean running = true;

        while (running) {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Record expense");
            System.out.println("0. Quit");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            input.nextLine(); // Clear the leftover newline character

            switch (choice) {
                case 1 -> {
                    System.out.print("Who paid? ");
                    String payerName = input.nextLine();

                    System.out.print("Total amount(₹): ");
                    double totalAmount = input.nextDouble();

                    int numFriends = 3;
                    double perPersonShare = totalAmount / numFriends;

                    String expenseLine = "%s paid ₹%.2f".formatted(payerName, totalAmount);
                    String shareLine = "Each person pays: ₹%.2f".formatted(perPersonShare);

                    System.out.println(expenseLine);
                    System.out.println(shareLine);
                }
                case 0 -> {
                    System.out.println("Good Bye!");
                    running = false; // Exit the loop
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
    }
}