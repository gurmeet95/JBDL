package threading;

public class Task2 extends Thread{
    @Override
    public void run(){
        System.out.println("Gurmeet "+Thread.currentThread());
    }
}
