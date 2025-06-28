package threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class VisitorCountMain {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service= Executors.newFixedThreadPool(4);
        VisitorCount vc=new VisitorCount();
        for(int i=1;i<=200;i++){
            service.submit(vc);
        }
        service.shutdown();
        service.awaitTermination(10, TimeUnit.MINUTES);
        System.out.println("People present in the hole "+vc.getCount());
    }
}
