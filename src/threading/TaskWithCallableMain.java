package threading;

import java.util.concurrent.*;

public class TaskWithCallableMain {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service= Executors.newSingleThreadExecutor();
        //ThreadPoolExecutor executor=new ThreadPoolExecutor(3,5,60, TimeUnit.SECONDS,new LinkedBlockingQueue<>());
        TaskWithCallable task =new TaskWithCallable();
        Future<String> out= service.submit(task); // not a blocking call
        System.out.println();
        System.out.println();
        System.out.println(out.get()); // out.get() is blocking value. // timeout pre defined
        // main is waiting on line 13 to get the value,once the value is given it will only then move to next line,
        // there is a timeout for this.
        service.shutdown();
        service.awaitTermination(10,TimeUnit.MINUTES);
        System.out.println("I am in main ");




    }
}
// friend of urs
// his mother is not well
// give me your debit card
// you do not have money in bank account
// u need it for your mother
// take the card,go to hospital
//pay the bill, that time my card will have some money.
