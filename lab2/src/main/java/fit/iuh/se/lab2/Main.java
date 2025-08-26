package fit.iuh.se.lab2;

// Main.java
public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Tạo nhiều luồng nạp tiền
        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(new DepositTask(account), "Deposit-" + i);
            t.start();
        }

        // Tạo nhiều luồng rút tiền
        for (int i = 0; i < 5; i++) {
            Thread t = new Thread(new WithdrawTask(account), "Withdraw-" + i);
            t.start();
        }
    }
}
