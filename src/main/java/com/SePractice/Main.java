package com.SePractice;

public class Main {
    public static void main(String[] args) {
        String welcome1 ="welcome to java";
        String welcome2 ="welcome to java";
        String welcome3 =new String("welcome to java 3 Is good");

        System.out.println(welcome1.compareTo(welcome3));
        System.out.println(welcome1.startsWith("welcome"));
        System.out.println("welcome".charAt(5) == welcome2.charAt(5));

//      String method .split()
        System.out.println("######     String method .split()");
        String[] tokens = welcome1.split(" ");
        for(String token:tokens){
            System.out.println(token);
        }
        System.out.println("######");




    }
}