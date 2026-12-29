package dowhile;

public class Pallendrome {

	public static void main(String[] args) {
		 int num =121;
		 int Moin =num;
		 int rev =0;
		 
		 do {
			 int rem = num%10;
			 rev = rev*10 + rem;
			 num = num/10;
					 
		 }while(Moin == rev);
		 
		 if (Moin == rev) {
	            System.out.println("Palindrome Number");
	        } else {
	            System.out.println("Not a Palindrome Number");
	        }

	}

}
