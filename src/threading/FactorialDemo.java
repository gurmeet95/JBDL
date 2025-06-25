package threading;


import java.util.Arrays;
import java.util.List;

// Single threaded program
public class FactorialDemo {
    public static void main(String[] args) {
        List<Integer> l1=Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14);
        l1.parallelStream().map(item -> getFactorial(item)).forEach(item -> System.out.println("Factorial of given number is "+item+ " done by Thread "+Thread.currentThread().getName()));
    // l1.parallelStream() generate 8 thread because of 8 core cpu, 1 Main thread 7 others.
    // l1.stream() only main thread execute this
    }
    public static int getFactorial(int num){
        int output=1;
        for(int i=2;i<=num;i++){
            output=output*i;
        }
        return output;

    }

}
