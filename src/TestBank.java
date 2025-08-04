public class TestBank {
    public static void main(String[] args) {
        CheckingAccount acc1 = new CheckingAccount(1.5);
        acc1.setFirstName("Selly");
        acc1.setLastName("Ricky");
        acc1.setAccountID(1001);

        acc1.deposit(200);
        acc1.processWithdrawal(250); // should trigger overdraft
        acc1.displayAccount();

        System.out.println("\nCreating second account...\n");
        CheckingAccount acc2 = new CheckingAccount(2.0);
        acc2.setFirstName("Alexa");
        acc2.setLastName("Rivers");
        acc2.setAccountID(1002);
        acc2.deposit(500);
        acc2.processWithdrawal(100); // normal withdrawal
        acc2.displayAccount();
    }
}
