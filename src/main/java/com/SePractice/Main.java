package com.SePractice;
import java.awt.*;
import java.io.Console;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//  hashSet
        Collection<String> name = new HashSet<>();
        name.add("James");
        name.add("John");
        name.add("Alex");

        for(String s: name){
            System.out.print("  "+s);
        }
        System.out.print("\n");

//  TreeSet
        Collection<String> names = new TreeSet<>();
        names.add("James");
        names.add("John");
        names.add("Alex");

        for (Iterator<String> it = names.iterator();
             it.hasNext(); ) {
            String s = it.next();
            System.out.print("  "+s);
        }
        System.out.print("\n");
//  linkedhashset
        Collection<String> names2 = new LinkedHashSet<>();
        names2.add("James");
        names2.add("John");
        names2.add("Alex");

        List<String> a = names2.stream().
                filter((nam) -> nam.startsWith("J")).toList();
        List<String> b = names2.stream().toList();

        for (String s: b){
            System.out.print("  "+s);
        }
        System.out.print("\n");
        System.out.print("\n");
        System.out.print("\n");

//  Arraylist
        Collection<String> newNames = new ArrayList<>();
        newNames.add("James");
        newNames.add("John");
        newNames.add("Alex");
        newNames.addAll(names);
        newNames.addAll(names2);
        for(String s: newNames){
            System.out.print("  "+s);
        }
        System.out.print("\n");
//  Linkedlist
        Collection<String> newNames2 = new LinkedList<>();
        newNames2.add("James");
        newNames2.add("John");
        newNames2.add("Alex");
        newNames2.addAll(names);
        newNames2.addAll(names2);
        for(String s: newNames2){
            System.out.print("  "+s);
        }
    }
}