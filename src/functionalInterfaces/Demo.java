package functionalInterfaces;
@FunctionalInterface // totally upto us we want it or not,but if we
//have this it worked as check won't allow us to
public interface Demo {
    void print(int a);
    default void getA(){
        System.out.println("A");
    }
    static void getB(){
        System.out.println("B");
    }


}
//This type of interface where we have only one abstract method-> functional interface.
// Lambda expressions work fine only with functional interfaces.