package Pack2;

import Pack1.Demo;

public class Demo2 extends Demo {

    void show() {

        System.out.println("The Marks Is " + marks);

    }

    public static void main(String[] args) {

        Demo2 d2 = new Demo2();

        d2.show();

    }
}