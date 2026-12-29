package Array;

public class ChocolateProblem {

	public static void main(String[] args) {
		 
int chocolate=5;
int wrapper=5;
int total=5;
 while(wrapper>=3) {
	 int freeChocolates = wrapper/3;
	 total += freeChocolates;
	 int remainingWrappers = wrapper%3;
	 wrapper= freeChocolates + remainingWrappers;
 }
 
 System.out.println("Total chocolates:" + total);
 System.out.println("Remaining wrappers:"+wrapper);

	}

}
