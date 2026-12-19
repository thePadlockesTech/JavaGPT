public class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private int balance;

    public BankAccount(String accountHolder, String accountNumber, int balance) {
        if(accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be blank");
        }
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be blank");
        }
        if(balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountHolder() { return accountHolder; }
    public String getAccountNumber() { return accountNumber; }
    public int getBalance() { return balance; }

    public void withdraw(int amount) throws InsufficientFundsException {
        if(amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be more than 0");
        }
        if(amount > balance) {
            throw new InsufficientFundsException("Withdraw amount cannot be more than balance");
        }
        balance -= amount;
    }
}
