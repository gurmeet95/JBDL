package streamsDemo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main1 {
    public static void main(String[] args) {
        List<Integer> l2 = Arrays.asList(1,2, 3, 4, 5, 6, 7, 8, 9, 10);
        Optional<Integer> sum = Optional.of(l2.stream().filter(integer -> integer % 2 == 0).
                map(integer -> integer * integer).
                reduce(0, ((integer, integer2) -> integer + integer2)));
        System.out.println(sum.get());
    }
}
// stream with lambda expression.

// sequential stream -> for loop

//parallel stream -> multiple element present in collection for every element new thread will create.
 //l1.parallelStream() or stream().parallel()
//parallel stream multiple threads all threads will try t compute.output wait for all the threads to be completed.
// sequential -> one way sequence.
// multithreading vs parallel streaming