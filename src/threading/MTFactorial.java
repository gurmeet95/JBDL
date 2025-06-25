package threading;

import java.math.BigInteger;

public class MTFactorial implements Runnable{
    private int num;
    MTFactorial(int num){
        this.num=num;
    }

    @Override
    public void run() {
      getFactorial();
    }
    private void getFactorial(){
        BigInteger output=BigInteger.ONE;
        int givenNumber=0;
        for(int i=2;i<=this.num;i++){
            output=output.multiply(BigInteger.valueOf(i));
            givenNumber=i;
        }
        System.out.println("Factorial of "+givenNumber+" is "  +output+ " done by Thread "+Thread.currentThread().getName());


    }
    //


}
