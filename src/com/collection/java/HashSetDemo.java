package com.collection.java;
import java.util.Iterator;

import java.util.Set;
import java.util.HashSet;

public class HashSetDemo {

    public static void main(String[] args) {

        Set<String> s1 = new HashSet<String>();

        s1.add("Apple");
        s1.add("orange");
        s1.add("Pineapple");
        s1.add("Kiwi");
        s1.add("mango");
        s1.add("grapes");
        
        System.out.println("Using Iterator to display");
        
        Iterator<String> it=s1.iterator();
        		while(it.hasNext()){
        		System.out.println(it.next());
        		}
        

        System.out.println("The elements in HashSet are: " + s1);
        for(Object obj:s1) {
        System.out.println(obj);	
        }
        
        HashSet s2=new HashSet();
        s2.add(100);
        s2.add(200);
        s2.add(300);
        s2.add(400);
        s2.add(500);
        
        System.out.println("The Elements in the HashSet are: "+s2);
        
        HashSet s3=new HashSet();
        
        s3.add("Red");
        s3.add("100");
        s3.add("4.5");
        s3.add("true");
        
        System.out.println("The Elements in the HashSet are: "+s3);
		
		s2.addAll(s3);  // merge karta hai s2 aur s3 ko
		System.out.println(s2);   
		s2.remove(true); // s3 me se true value delete karega
		System.out.println("The Elements in the HashSet are: "+s2);
		
		s2.removeAll(s3);
		System.out.println("The Elements in the HashSet are: "+s2);
		System.out.println("The Elements in the HashSet are: "+s2.size());
		System.out.println("The Elements in the HashSet are: "+s2.isEmpty());  // agar empty hai toh true return karega
		System.out.println("The Elements in the HashSet are: "+s2.contains(100)); // agar s2 100 contain karta hai toh true aayega
		
		HashSet s4=new HashSet(Set.of("Red","Green", "Blue"));
		System.out.println();
		
    }
}