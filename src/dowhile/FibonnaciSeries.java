package dowhile;

public class FibonnaciSeries {

	public static void main(String[] args) {
		int a =0;
		int b=1;
		
		do {
			System.out.println(a);
			int c = a+b;
			a=b;
			b=c;
		}while (a<=100);
		

	}

}
