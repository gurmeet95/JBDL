package org.Collection;

public class Client {
    public static void main(String[] args) {
        // KeyAnalyzer k=new ListKeyAnalyzerImpl();
       // KeyAnalyzer k=new SetKeyAnalyzerImpl();
         KeyAnalyzer k=new HashMapKeyAnalyzerImpl();
         k.storeKey("Pen");
         k.storeKey("Pencil");
         k.storeKey("AC");
         k.storeKey("Pen");
         k.storeKey("Laptop");
         k.storeKey("Charger");
         k.storeKey("Pen");
         k.storeKey("AC");
         System.out.println(k.fetchKeysWithCount());
         System.out.println(k.gettop5());



    }
}
// Project - Every time user search something in search bar that data need to store and return back to PM.
// Need some method to store the values
// Need a method to return the data to Project Manager
// do something with tree map to return data in descending order