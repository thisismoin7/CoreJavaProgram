package com.strings.demo;


interface Test1 {
	void show();
}

interface Test2 {
	void display();
}

public class XYZ implements Test1, Test2 {

	@Override
	public void show() {
		System.out.println("show() method from Test1");
	}

	@Override
	public void display() {
		System.out.println("display() method from Test2");
	}

	public static void main(String[] args) {
		XYZ obj = new XYZ();
		obj.show();
		obj.display();
	}
}