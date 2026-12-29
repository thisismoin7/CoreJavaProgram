package com.collection.java;
import java.util.*;

public class StackDemo {
	public static void main(String[] args) {
		Stack a1 =new Stack();
		a1.push("Lion");
		a1.push("Tiger");
		a1.push("Elephant");
		System.out.println("Stack: "+a1);
		a1.pop();
		System.out.println("Pop:"+a1);
		a1.add("Leopard");
		System.out.println("Add:"+a1);
		a1.insertElementAt("Cheetah", 1);
		System.out.println("InsertElementat:"+a1);
		System.out.println("peek:"+a1.peek());
		System.out.println("search(Object):"+a1.search("Tiger"));
		System.out.println("isEmpty:"+a1.isEmpty());
		System.out.println("Capacity"+a1.capacity());
		System.out.println("Size:"+a1.size());
		System.out.println("Contains:"+a1.contains("Lion"));
		System.out.println("firstElement:"+a1.firstElement());
		System.out.println("lastElement:"+a1.lastElement());
		
		System.out.println("Using for Loop");
		for(int i=0;i<a1.size();i++) {
			System.out.println(a1.get(i));
		}
		System.out.println("Using for each loop");
		for(Object obj:a1) {
			System.out.println(obj);
		}
		
		
	}
}