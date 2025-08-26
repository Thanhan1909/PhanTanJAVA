package fit.iuh.se.lab2;

// BankAccount.java
public class BankAccount {
    private int balance = 0; // Số dư tài khoản ban đầu
    private final int LIMIT = 100000; // Giới hạn tối đa
    private final Object lock = new Object(); // Đối tượng khóa

    // Phương thức nạp tiền
    public void deposit(int amount) throws InterruptedException {
        synchronized (lock) {
            // Nếu số dư đã đạt tới LIMIT thì chờ cho đến khi có rút tiền
            while (balance + amount > LIMIT) {
                System.out.println(Thread.currentThread().getName() + " chờ: số dư tối đa đạt " + balance);
                lock.wait();
            }
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " nạp: " + amount + " | Số dư = " + balance);
            lock.notifyAll(); // Thông báo cho các luồng khác
        }
    }

    // Phương thức rút tiền
    public void withdraw(int amount) throws InterruptedException {
        synchronized (lock) {
            // Nếu số dư không đủ thì chờ
            while (balance < amount) {
                System.out.println(Thread.currentThread().getName() + " chờ: không đủ tiền, số dư hiện tại " + balance);
                lock.wait();
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " rút: " + amount + " | Số dư = " + balance);
            lock.notifyAll(); // Thông báo cho các luồng khác
        }
    }

    public int getBalance() {
        return balance;
    }
}
