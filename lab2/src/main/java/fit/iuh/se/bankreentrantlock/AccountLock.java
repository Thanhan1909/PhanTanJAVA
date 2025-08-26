package fit.iuh.se.bankreentrantlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AccountLock {
    private String STT;
    private String name;
    private double balance;
    private static Lock l= new ReentrantLock();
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

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        balance = balance;
    }

    public AccountLock(String STT, String name, double balance) {
        this.STT = STT;
        this.name = name;
        balance = balance;
    }
    public void deposit(double amount){
        try{
            l.lock();
            if (amount>0){
                this.balance+=amount;
            }
        }
        finally {
            l.unlock();
        }
    }
    public double withdraw(double amount){
        try{
            l.lock();
            if(amount>balance){
                return 0;
            }
            balance-=amount;
        }
        finally {
            l.unlock();
        }
        return amount;
    }

}
