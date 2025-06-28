package threading;

import java.util.concurrent.atomic.AtomicInteger;

public class VisitorCount implements Runnable{
   // private  int count;
    // instead of int use AtomicInteger to prevent race condition.
    private AtomicInteger count;
    public VisitorCount(){
       // this.count=0;
          this.count=new AtomicInteger(0);
    }

    @Override
    public void run() {
       // addCount();
        count.getAndAdd(1);

    }
//    public synchronized void addCount(){
//        count++;
//    } For race condition dont go for synchronized at any time.This is older way.


    public  int getCount() {
        return count.get();
    }

}
