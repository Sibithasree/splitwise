import java.util.Scanner;
class splitwiseApp {
    public static void main(String[] args) {
        System.out.println("===SPLITWISE===");
        System.out.println("Track shared expense with friends");
        System.out.println("Ready, More feature coming in next lessons");
        Scanner input = new Scanner(System.in);
        System.out.println("Who paid?");
        String payerName = input.nextLine();
        System.out.println("Total amount(₹) /");
        double totalAmount = input.nextDouble();
        int numFriends = 3;
        System.out.println(totalAmount);
        System.out.println(numFriends);
        double perPersonShare = totalAmount/numFriends;
        System.out.println(perPersonShare);
        System.out.println(payerName);
        String expenseLine = "%s paid %.2f".formatted(payerName, totalAmount);
        String shareLine = "Each person pays: %2f".formatted(perPersonShare);
        System.out.println(expenseLine);
        System.out.println(shareLine);
    }
}