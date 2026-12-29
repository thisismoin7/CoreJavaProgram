package com.collection.java;

import java.util.*;

public class GenericDemo {

    

 public static void main(String[] args) {

       ArrayList<String> a1 = new ArrayList<String>();

       a1.add("Apple");
        a1.add("Orange");
        System.out.println("List: "+a1);

        ArrayList<Integer> a2 = new ArrayList<Integer>();

        a2.add(100);
         a2.add(200);

      
       System.out.println("List: " +a2);
    }
}