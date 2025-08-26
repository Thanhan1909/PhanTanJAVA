package fit.iuh.se.banksyncwaitnotify;

public class AccountSync {
    private String STT;
    private String name;
    private Double balance;

    public String getSTT() {
        return STT;
    }

    public void setSTT(String STT) {
        this.STT = STT;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public AccountSync(String STT, String name, Double balance) {
        this.STT = STT;
        this.name = name;
        this.balance = balance;
    }
    public synchronized void deposit(double amount){
        if(amount>0){
            this.balance+=amount;
            notifyAll();
            System.out.println("Thread " + Thread.currentThread().getName() +  " Deposited " + amount + " - balance " + balance);
        }
    }
    public synchronized double withdraw(double amount){
        while(amount>balance){
            System.out.println("Thread " + Thread.currentThread().getName() +  ". Not enough money. balance " + balance);
            try{
                wait(1000);
            }catch (InterruptedException e){
                throw new RuntimeException(e);
            }
        }
        balance -= amount;
        System.out.println("Thread " + Thread.currentThread().getName() +  " Withdraw " + amount + " Balance " + balance);
        return amount;
    }

}
