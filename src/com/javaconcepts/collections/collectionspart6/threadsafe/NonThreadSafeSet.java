package com.javaconcepts.collections.collectionspart6.threadsafe;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class NonThreadSafeSet {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(12);
        set.add(11);
        set.add(33);
        set.add(4);

        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            int val = iterator.next();
            if (val == 11) {
                // iterator.remove(); // we can only remove
                set.add(9); // we should not be able to add in the set as its not thread safe
            }
        }
        set.forEach(System.out::println);
    }
}
