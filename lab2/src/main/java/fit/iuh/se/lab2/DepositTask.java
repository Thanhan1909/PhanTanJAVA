package fit.iuh.se.lab2;

// DepositTask.java
public class DepositTask implements Runnable {
    private BankAccount account;

    public DepositTask(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        try {
            while (true) {
                account.deposit(100); // Nạp 100 USD
                Thread.sleep(50);     // Nghỉ chút để dễ quan sát
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
