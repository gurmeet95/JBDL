package threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MemoryConsistencyMain {
    public static void main(String[] args) {
        ExecutorService service= Executors.newFixedThreadPool(2);
        TaskWithMemoryConsistencyIssue task=new TaskWithMemoryConsistencyIssue("W");
        TaskWithMemoryConsistencyIssue task1=new TaskWithMemoryConsistencyIssue("R");
        service.submit(task);
        service.submit(task1);
        service.shutdown();
    }
}
