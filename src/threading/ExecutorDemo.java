package threading;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemo {
    public static void main(String[] args) {
        ExecutorService service= Executors.newFixedThreadPool(4);
        ExecutorService executor=Executors.newSingleThreadExecutor();
        ExecutorService executorService=Executors.newCachedThreadPool();
    }
    /* When to use - SingleThreadExecutor
     when we don't want to disturb main thread
     and other to be there(Create a separate)
     */
    // CachedThreadPool- whenever we have a very small task


}
