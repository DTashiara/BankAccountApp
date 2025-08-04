public class CheckingAccount extends BankAccount {
    private double interestRate;

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    public void processWithdrawal(double amount) {
        if (amount > balance) {
            balance -= (amount + 30); // overdraft fee
            System.out.println("Overdraft! A $30 fee has been charged.");
        } else {
            balance -= amount;
        }
    }

    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
