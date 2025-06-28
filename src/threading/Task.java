package threading;

public class Task implements Runnable{
    @Override
    public void run() {
        // Whatever task want to do in parallelism.
        System.out.println("Gurmeet with Thread "+Thread.currentThread());
       // System.out.println("Only print thread name "+Thread.currentThread().getName());


    }


}
