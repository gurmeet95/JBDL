package org.Collection;

import java.util.ArrayList;
import java.util.List;

public class ListKeyAnalyzerImpl implements KeyAnalyzer{
    private List<String> keys;
    public ListKeyAnalyzerImpl(){
        keys=new ArrayList<>(); // Lazy initialization is better approch not early.
             // new LinkedList();
           // new Vector();
        // Internally vector worked as same as ArrayList but vector is thread safe
        // and grow twice, but vector is very slow that's why nowadays we
        // are not using vector in real world projects.

    }


    @Override
    public void storeKey(String key) {
        keys.add(key);

    }

    @Override
    public List<String> fetchKeys() {
        return keys;
    }
}
