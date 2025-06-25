package streamsDemo;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

public class Practice<T> {



    public static void main(String[] args) {

        List<Integer> l1 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Integer sum=0;
        for(int i=0;i<l1.size();i++){
            if(l1.get(i)%2!=0){
                sum+=l1.get(i)*l1.get(i);

            }

        }
        System.out.println(sum+" From iterative way");

        Integer x=l1.stream().filter(new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer%2!=0;
            }
        }).map(new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer integer){
                return integer*integer;
            }
        }).reduce(0, new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer integer, Integer integer2) {
                return integer+integer2;
            }
        });
        System.out.println(x+" Sum from declaratvie name way");

        int y=l1.stream().filter(integer -> integer%2!=0).map(integer -> integer*integer).
                reduce(0,(integer, integer2) -> integer+integer2);
        System.out.println(y+" Sum from Lambda Stream Function");

    }
}
