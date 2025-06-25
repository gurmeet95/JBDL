package threading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MTClient2 {
    public static void main(String[] args) {
        Long startTime=System.currentTimeMillis();

        List<Integer> l1= Arrays.asList(1,2,3,4000,5,6,7,8000,9,10);
        List<Thread> threadList=new ArrayList<>();
        l1.stream().forEach(item -> {

            MTFactorial m1=new MTFactorial(item);
            Thread t1=new Thread(m1);
            t1.start();
            threadList.add(t1);

        });
        threadList.stream().forEach(thread -> {
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Long endTime= System.currentTimeMillis();
        System.out.println("I am in main thread "+Thread.currentThread().getName());
        System.out.println("Total time is "+(endTime-startTime));
    }
    // This is pure parallelism.
}
