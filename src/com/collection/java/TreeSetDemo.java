package com.collection.java;
import java.util.*;

public class TreeSetDemo {

	public static void main(String[] args) {

		TreeSet t1 = new TreeSet();

		// 1. add()
		t1.add("Apple");
		t1.add("orange");
		t1.add("pine-apple");
		t1.add("Banana");
		System.out.println("The Elements in the TreeSet are: " + t1);

		TreeSet t2 = new TreeSet(Set.of(800, 200, 300, 400, 500));
		System.out.println("The Elements in the TreeSet are: " + t2);

		// 2. remove()
		t1.remove("orange");
		System.out.println("After remove(orange): " + t1);

		// 3. contains()
		System.out.println("Contains Apple? " + t1.contains("Apple"));
		System.out.println("Contains Mango? " + t1.contains("Mango"));

		// 4. size()
		System.out.println("Size of t1: " + t1.size());

		// 5. isEmpty()
		System.out.println("Is t1 empty? " + t1.isEmpty());

		// 6. addAll()
		TreeSet t3 = new TreeSet();
		t3.add(100);
		t3.add(200);
		t3.addAll(t2);
		System.out.println("After addAll(t2) in t3: " + t3);

		// 7. retainAll()
		TreeSet t4 = new TreeSet(Set.of(200, 300, 999));
		t3.retainAll(t4);
		System.out.println("After retainAll(t4) in t3: " + t3);

		// 8. removeAll()
		t2.removeAll(Set.of(800, 500));
		System.out.println("After removeAll in t2: " + t2);

		// 9. Set.copyOf()
		Set copy = Set.copyOf(t1);
		System.out.println("Immutable copy of t1: " + copy);

		// TreeSet navigation methods
		TreeSet t5 = new TreeSet(Set.of(800, 200, 300, 400, 500));
		System.out.println("The Elements in the TreeSet are: " + t5);

		System.out.println(t1.first());
		System.out.println(t1.last());
		System.out.println(t1.headSet("Pineapple"));
		System.out.println(t1.tailSet("Pineapple"));
		System.out.println(t1.subSet("Apple", "Pineapple"));
		System.out.println(t1.descendingSet());

		System.out.println(t1.pollFirst());
		System.out.println(t1.pollLast());
		System.out.println(t1.getFirst());   // Java 21+
		System.out.println(t1.getLast());    // Java 21+
		System.out.println(t1.size());

		// t1.addFirst("Moin");   // not supported in TreeSet
		// t1.addLast("Shaikh");  // not supported in TreeSet

		System.out.println("The Elements in the TreeSet are: " + t1);   // [Banana]

		// t1 has only [Banana] now, so add one more element
		t1.add("Kiwi");
		System.out.println("After adding Kiwi: " + t1);   // [Banana, Kiwi]

		t1.removeFirst();   // removes Banana (Java 21+)
		t1.removeLast();    // removes Kiwi (Java 21+)
		System.out.println("The Elements in the TreeSet are: " + t1);   // []

		System.out.println("Reversed view: " + t1.reversed());   // [] (Java 21+)
		System.out.println("The Elements in the TreeSet are: " + t1);   // []
	}
}