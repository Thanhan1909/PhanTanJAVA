package fit.iuh.se.lab2;

// WithdrawTask.java
public class WithdrawTask implements Runnable {
    private BankAccount account;

    public WithdrawTask(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        try {
            while (true) {
                account.withdraw(100); // Rút 100 USD
                Thread.sleep(50);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

