package fit.iuh.se.BankNormal;

public class Account {
    private double balance;
    private String Name;
    private String STTacc;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSTTacc() {
        return STTacc;
    }

    public void setSTTacc(String STTacc) {
        this.STTacc = STTacc;
    }

    public Account(double balance, String name, String STTacc) {
        this.balance = balance;
        Name = name;
        this.STTacc = STTacc;
    }
    public void deposit(double amount){
        if(amount>0){
            this.balance+=amount;
        }
    }
    public double withdraw(double amount){
        if(amount>balance){
            return 0;
        }
            balance-=amount;
            return amount;

    }
}
