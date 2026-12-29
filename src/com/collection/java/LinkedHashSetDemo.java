package com.collection.java;

import java.util.*;


public class LinkedHashSetDemo {
	public static void main(String[] args) {
		Set s1 =new LinkedHashSet();
		s1.add("Apple");
		s1.add("Banana");
		s1.add("Orange");
		s1.add("Pineapple");
		s1.add("Kiwi");
		s1.add("Mango");
		s1.add("Grapes");
		s1.add("Red");
		s1.add("Green");
		s1.add("Blue");
		
		System.out.println("The Elements in the HashSet s1 are: "+s1);
		
		
		System.out.println("****The Elements in the HashSet s1 are: *******");
		for(Object obj:s1) {
			System.out.println(obj);
		}

		LinkedHashSet s2 = new LinkedHashSet();
		s2.add(100);
		s2.add(200);
		s2.add(300);
		s2.add(400);
		s2.add(500);
		
		System.out.println("The Elements in the HashSet s2 are: "+s2.contains(100));
		System.out.println("The Elements in the HashSet s2 are: "+s2);
		
		
		LinkedHashSet s3 = new LinkedHashSet();
		
		s3.add("Red");
		s3.add(100);
		s3.add(4.5);
		s3.add(true);
		
		System.out.println("The Elements in the HashSet s3 are: "+s3);
		
		s2.addAll(s3);
		System.out.println(s2);
		s2.remove(true);
		System.out.println("The Elements in the HashSet s2 are: "+s2);
		
		s2.removeAll(s3);
		System.out.println("The Elements in the HashSet s2 are: "+s2);
		System.out.println("The Elements in the HashSet s2 are: "+s2.size());
		System.out.println("The Elements in the HashSet s2 are: "+s2.isEmpty());
		System.out.println("The Elements in the HashSet s2 are: "+s2.contains(100));
		
		
		LinkedHashSet s4= new LinkedHashSet(Set.of("Red","Green","Blue"));
		System.out.println("The elements in the HashSet s4 are: "+s4);
		
		s1.retainAll(s4);
		System.out.println("The COMMON elements in the HashSet s1 are: "+s1);

		Set s5 =Set.copyOf(s4);
		System.out.println("After copied elements in HashSet are: "+s5);
		
	}
}