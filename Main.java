public class Main {

    public static void main(String[] args) {

        Account acc = new Account(1001, "Ali", 500);

        acc.deposit(200);

        try {

            acc.withdraw(800);

        } catch (InvalidAmountException e) {

            System.out.println("Error: " + e.getMessage());

        }

        System.out.println("Balance: " + acc.getBalance());
    }
}