package dowhile;

public class Armstrong {

	public static void main(String[] args) {
		int num =153;
		int Moin = num;
		int sum = 0;
		
		do {
			int rem = num%10;
			sum = sum + (rem*rem*rem);
			num = num/10;
		}while(num!=0);
		 if (Moin == sum) {
	            System.out.println("Armstrong Number");
	        } else {
	            System.out.println("Not an Armstrong Number");
	        }
	}

}
