package com.collection.java;
import java.util.*;
public class vectorDemo {
	
public static void main(String[] args) {
			Vector a1 = new Vector();
			
			a1.addElement("Apple");
			a1.add("Banana");
			a1.set(0,"Orange");
			a1.setElementAt("Grapes", 1);
			a1.insertElementAt("Mango", 1);
			System.out.println("Elements of vector: "+a1);
			
			Enumeration<String> e=a1.elements();
			while(e.hasMoreElements()){
			System.out.println(e.nextElement());
			}
			
		}
	}
