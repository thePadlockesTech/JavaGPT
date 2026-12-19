import java.io.IOException;

public class Main {
    public static void main(String[] args) {
//        submitTransaction(500, true);
//        submitTransaction(250, false);
//        submitTransaction(0, true);
//        submitTransaction(-100, true);
//        submitTransaction(1000, true);

        BankAccount bankAccount = new BankAccount("John Smith",
                "100001", 1000);
        processWithdraw(bankAccount, 200);
        processWithdraw(bankAccount, 900);
        processWithdraw(bankAccount, -50);
        processWithdraw(bankAccount, 0);
        processWithdraw(bankAccount, 300);
        processWithdraw(bankAccount, 500);
        processWithdraw(bankAccount, 100);
    }


static void processTransaction(int amount, boolean serviceAvailable) throws IOException {
    if (amount <= 0) {
        throw new IllegalArgumentException("Amount must be greater than 0");
    }
    if (!serviceAvailable) {
        throw new IOException("Service unavailable");
    }
    System.out.println("Transaction successful; Amount: " + amount);
}

static void submitTransaction(int amount, boolean serviceAvailable) {
    try {
        processTransaction(amount, serviceAvailable);
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally{
        System.out.println("Transaction processing completed.\n");
    }
}

public static void processWithdraw(BankAccount account, int amount)
{
    try {
        account.withdraw(amount);
        System.out.println("Successfully withdrew $" + amount);
    } catch(IllegalArgumentException e) {
        System.out.println(e.getMessage());
    } catch (InsufficientFundsException e) {
        System.out.println(e.getMessage());
    }finally {
        System.out.println("Remaining balance: $" + account.getBalance() + "\n");
    }
}



}
