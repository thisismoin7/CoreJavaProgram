package Hw;

public class welcome {

	public static void main(String[] args) {
		String str = "WELCOME";

        for (int i = 1; i <= str.length(); i++) {
          for (int j = 0; j < i; j++) {
                System.out.print(str.charAt(j));
            }

            System.out.println();
        }
    }
	}


