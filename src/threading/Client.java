package threading;

public class Client {
    public static void main(String[] args) {
        System.out.println("I am going to know about threading");
        Task t1 = new Task();
        System.out.println();
        t1.run();
        Thread thread = new Thread(t1);
        Thread thread1=new Thread(t1);
        thread.start(); // before starting this threadState=0;
        thread1.start();
      //  thread.start(); it will give exception,IllegalthreadState exception becuase now thread state is not zero.
      Thread t2=new Task2();
      t2.start();
      Thread t3=new Task2();
      t3.start();
    }
}
