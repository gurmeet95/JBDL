package functionalInterfaces;

public class Client {
    public static void main(String[] args) {
        // We can not create object of Interface.
        Demo d1= new Demo(){
            // This is annonyoms class
            @Override
            public void print(int a){
                System.out.println("Printing A "+a);
            }

        };
        d1.print(12);
        Demo d2=(int a)-> System.out.println(a+" Printing from Lambda");//similar code from line 6 to 10
        d2.print(14);



    }
}
//one abstract method i.e lambda expressions only work with Functional Interfaces.
// () if not there then we are not calling a method,we are calling parameter.
