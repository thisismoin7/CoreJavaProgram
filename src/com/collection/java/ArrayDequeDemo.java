package com.collection.java;

import java.util.*;

public class ArrayDequeDemo {

    public static void main(String[] args) {

        ArrayDeque a1 = new ArrayDeque();

        a1.add("Cat");
        a1.add("Dog");

        a1.addFirst("Lion");
        a1.addLast("Tiger");

        System.out.println(a1);

        a1.offerFirst("Elephant");
        a1.offerLast("Horse");

        System.out.println(a1);

        a1.add("Monkey");
        a1.offer("Rabbit");

        System.out.println(a1);

        a1.push("Fox");

        System.out.println(a1);

        System.out.println(a1.removeFirst());
        System.out.println(a1.removeLast());

        System.out.println(a1.pollFirst());
        System.out.println(a1.pollLast());

        System.out.println(a1.remove());
        System.out.println(a1.poll());

        System.out.println(a1);

        System.out.println(a1.pop());

        a1.add("Cat");
        a1.add("Dog");
        a1.add("Cat");
        a1.add("Dog");

        System.out.println(a1);

        a1.removeFirstOccurrence("Cat");

        System.out.println(a1);

        a1.removeLastOccurrence("Dog");

        System.out.println(a1);

        System.out.println(a1.getFirst());
        System.out.println(a1.getLast());

        System.out.println(a1.peekFirst());
        System.out.println(a1.peekLast());

        System.out.println(a1.element());
        System.out.println(a1.peek());

        System.out.println(a1.contains("Cat"));

        System.out.println(a1.isEmpty());

        System.out.println(a1.size());

    }
}