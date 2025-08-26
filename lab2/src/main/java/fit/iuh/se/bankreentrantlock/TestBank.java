package fit.iuh.se.bankreentrantlock;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class TestBank {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        AccountLock account = new AccountLock("0001", "Account1", 100.0D);
        double money=0.0D;
        Callable<Double> withdraw=()->{
            return account.withdraw(1.0);
        };
        ExecutorService service= Executors.newCachedThreadPool();
        List<Future<Double>> future=new ArrayList<Future<Double>>();
        for (int i =0;i<100;i++){
            future.add(service.submit(withdraw));
        }
        service.shutdown();
        while(!service.isTerminated()){

        }
        for (Future<Double>f:future){
            money+=f.get();
        }
        System.out.println("Money: " + money);
        System.out.println("Balance: " + account.getBalance());
    }
}
