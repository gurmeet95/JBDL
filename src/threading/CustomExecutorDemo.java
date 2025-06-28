package threading;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CustomExecutorDemo {
    public static void main(String[] args) {
        ThreadPoolExecutor executor= new ThreadPoolExecutor
                (3,5,60, TimeUnit.SECONDS,new LinkedBlockingQueue<>());
        Task task=new Task();
        executor.submit(task);
        for(int i=0;i<200;i++){
            executor.submit(task);
        }
        executor.shutdown(); //signal that after this shutdown,you can not submit more task.
        //executor.submit(task); this will give error because executor is shutdown
        //executor.shutdownNow() shutdown immidately no matter how much task is completed,how much is pending.
        try {
            executor.awaitTermination(10,TimeUnit.MINUTES); //main will wait here for 10 minutes for other thread to complete there task.
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("I am in main"); //This line is always print at last due to awaitTermination maximum wait is 10 minute.
    }
    //ArrayBlocking queue has capacity,it will give error if task is more than maxpool+capacity(Generally)
    // LinkedBlockingQueue has no capacity,Grow dynamically, hence it will not give us exception like ArrayBlockingQueue.
   // With LinkedBlocking only 3(corePoolSize) thread will create because Blocking Queue will never be full.
    // we can also define capacity in LinkedBlocking queue.
}
