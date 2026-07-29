import java.util.ArrayList;
import java.util.Scanner;

public class SplitwiseApp {

    public static void addFriend(Scanner input, ArrayList<String> friends) {
        System.out.print("Friend name: ");
        String friendName = input.nextLine();
        friends.add(friendName);
        System.out.println("Added " + friendName + ".");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<String> friends = new ArrayList<>();

        System.out.println("=== Splitwise Console ===");
        System.out.println("Track shared expenses with friends.");
        System.out.println("Ready. More features coming in the next lessons.");

        while (true) {

            System.out.println("\n=== Menu ===");
            System.out.println("1. Record expense");
            System.out.println("2. Add friend");
            System.out.println("3. List friends");
            System.out.println("0. Quit");
            System.out.print("Choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> {

                    if (friends.isEmpty()) {
                        System.out.println("No friends yet. Add friends first (option 2).");
                        break;
                    }

                    System.out.print("Who paid? ");
                    String payer = input.nextLine();

                    System.out.print("Total amount (₹)? ");
                    double amount = input.nextDouble();
                    input.nextLine();

                    int numFriends = friends.size();
                    double eachPays = amount / numFriends;

                    System.out.printf("%s paid %.2f%n", payer, amount);
                    System.out.printf("Each person pays: %.2f%n", eachPays);
                }

                case 2 -> addFriend(input, friends);

                case 3 -> {
                    if (friends.isEmpty()) {
                        System.out.println("No friends yet.");
                    } else {
                        System.out.println("Friends:");
                        for (String name : friends) {
                            System.out.println("- " + name);
                        }
                    }
                }

                case 0 -> {
                    System.out.println("Goodbye!");
                    input.close();
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }
}