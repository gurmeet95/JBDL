package org.Collection;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static  void main(String[] args) {
        List l1=new ArrayList<>();
       // List<Object> l1=new ArrayList<>(); this is same as line 8.
        // this list treated everything as object hence we can pass any-type data.
        l1.add("hi");
        l1.add(1);
        System.out.println(l1);
    }
}
