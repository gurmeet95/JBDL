package generics;

import java.util.ArrayList;
import java.util.List;

public class WildCard {
   void wc(){
       List<Integer> l1=new ArrayList<>();
       l1.add(4);
       l1.add(7);
       l1.add(14);
       printList(l1);
       //List<Integer> work fine
       //List<Object> give error,because expecting Integer List.
       //List<?> wild card,it says i dont know wht typye of list is coming just print it.

   }
   public static void printList(List<?> list){
     //  List list -> Coming as List of object
       // List<?> -> coming as list of Integer
       //List of certain type where we are not sure about the type
       System.out.println(list);
   }



    public static void main(String[] args) {
        WildCard w=new WildCard();
        w.wc();


    }



}
