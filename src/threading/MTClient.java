package threading;

import java.util.Arrays;
import java.util.List;

public class MTClient {


    public static void main(String[] args) {
        Long startTime=System.currentTimeMillis();
        //main is here
        List<Integer> l1=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        // main
       // List<Integer> l1= Arrays.asList(1000,2000,3000,4000,5000,6000,7000,8000,9000,10000);
        l1.stream().forEach(item -> {
            //main //again main here
            MTFactorial m1=new MTFactorial(item);
            // main ->thread 0 ->thread 1
            Thread t1=new Thread(m1);
            // thread0 started //thread1 started and so on
            t1.start();
            try {
                t1.join(); // now with help of join we will get total time of system.
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Long endTime= System.currentTimeMillis();
        // main here, previous threads started but not completed thats why this is printing first.
        System.out.println("I am in main thread "+Thread.currentThread().getName());
     // we can not predict which thread will come first/completed first.
        System.out.println(endTime-startTime); // this time is not total time here it is of main thread only.
        //main is not bounded to other threads,once its start the thread it will go to next line.

    }
    // join -> main is running, any other thread join it, now main will wait for it to be completed,once its completed main will go along with it.
    // but join() can not help us to achieve parallelism.
}
