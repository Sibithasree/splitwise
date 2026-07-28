class splitwiseApp {
    public static void main(String[] args) {
        System.out.println("===SPLITWISE===");
        System.out.println("Track shared expense with friends");
        System.out.println("Ready, More feature coming in next lessons");
        double totalAmount = 500.0;
        int numFriends = 3;
        String payerName = "Riya";
        System.out.println(totalAmount);
        System.out.println(numFriends);
        double perPersonShare = totalAmount/numFriends;
        System.out.println(perPersonShare);
        System.out.println(payerName);
        String expenseLine = payerName + " paid ₹" + totalAmount;
        String shareLine = "Each person pays:" + perPersonShare;
        System.out.println(expenseLine);
        System.out.println(shareLine);
    }
}