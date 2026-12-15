package com.javaconcepts.collections.collectionspart6.treeset;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        // Custom comparator for descending order
        // Set<Integer> treeSet = new TreeSet<>((Integer a, Integer b) -> b - a);

        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(2);
        treeSet.add(77);
        treeSet.add(82);
        treeSet.add(63);
        treeSet.add(5);

        Iterator<Integer> iterable2 = treeSet.iterator();
        while (iterable2.hasNext()) {
            int val = iterable2.next();
            System.out.println(val);
        }
    }
}
