

public class ArmStrong {

    public static void main(String[] args) {

        int num = 153;
        int Moin = num;
        int sum = 0;

        while (num != 0) {

            int rem = num % 10;
            sum = sum + (rem * rem * rem);
            num = num / 10;

        }

        if (Moin == sum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}