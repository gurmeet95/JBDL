package streamsDemo;

import java.util.List;
import java.util.Arrays;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    //num collection -> list,set,Array
    // Check num is even or odd
    // even square it
    // return sum of all square
    //1,2,3,4,5,6,7,8,9,10
    // 2,4,6,8,10
    public static void main(String[] args) {
        List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int sum = 0;
        //itterative way
        for (int i = 0; i < l1.size(); i++) {
            if (l1.get(i) % 2 == 0) {
                sum += l1.get(i) * l1.get(i);
            }
        }
        System.out.println("Sum from itrterative way is " + sum);
      int out=  l1.stream().filter(new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer % 2 == 0;
            }
        }).map(new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer integer) {
                return integer * integer;
            }


        }).reduce(0, new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer integer, Integer integer2) {
                return integer + integer2;
            }
        });
        System.out.println("Sum with declarative way is "+out);
    }
}
//complexity for loop and declarative stream is same;

