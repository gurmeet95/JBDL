package generics;

public class Printer <T>{
    // T here is working as Parameter(T,A,C,etc)
    T data;
    public Printer(T data){
        this.data=data;
    }
    public void print(){
        System.out.println(data);
    }
    public<T> void printData(T data){
        System.out.println(data);
    }
    public static <T> void printData1(T data){
        System.out.println(data);
    }


}
