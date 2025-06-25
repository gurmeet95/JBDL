package generics;

public class AnimalPrinter<T extends Animal> {

    T data;
    public AnimalPrinter(T data){
        this.data=data;
    }
    public void printAnimal(){
        System.out.println(data);
    }

    public static void main(String[] args) {
       // AnimalPrinter<Integer> printAnimal=new AnimalPrinter<Integer>();
        // this Not allowed because Integer is not subclass of Animal,T extends Animal
        AnimalPrinter<Cat> printAnimal1=new AnimalPrinter<Cat>(new Cat());
        // <T extends Animal & Serializable> Always first pass class then interface
        printAnimal1.printAnimal();
    }
}
