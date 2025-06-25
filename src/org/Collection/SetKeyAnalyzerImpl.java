package org.Collection;

import java.util.*;

public class SetKeyAnalyzerImpl implements KeyAnalyzer{
   public Set<String> keySet;
    public SetKeyAnalyzerImpl(){
       // keySet=new HashSet<>(); //Unordered
        // keySet=new LinkedHashSet<>(); //Ordered
        keySet=new TreeSet<>();

    }

    @Override
    public void storeKey(String key) {
          keySet.add(key);
    }

    @Override
    public List<String> fetchKeys() {
        return List.copyOf(keySet);
    }
}
