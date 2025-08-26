package fit.iuh.se.banksyncwaitnotify;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class TestBank {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        AccountSync acc= new AccountSync("01","tien",100.0D);
        double money = 0.0;
        Callable<Double> withdraw =()->{
            return acc.withdraw(300.0D);
        };
        Runnable deposit=()->{
            for (int i = 0; i<10;i++){
                acc.deposit(20.0D);
                try{
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        ExecutorService service= Executors.newCachedThreadPool();
        List<Future<Double>> future=new ArrayList<Future<Double>>();
        service.submit(deposit);
        future.add(service.submit(withdraw));
        service.shutdown();
        while (!service.isTerminated()){

        }
        for (Future<Double>f:future){
            money+=f.get();
        }
        System.out.println("Money: " + money);
        System.out.println("Balance: " + acc.getBalance());
    }
}
