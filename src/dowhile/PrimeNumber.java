package dowhile;

public class PrimeNumber {

    public static void main(String[] args) {

        int num = 7;
        int i = 1;
        int count = 0;

        do {

            System.out.println(i);

            if (num % i == 0) {
                count++;
            }

            i++;

        } while (i <= num);

        if (count == 2) {
            System.out.println(num + " is a Prime Number");
        } else {
            System.out.println(num + " is not a Prime Number");
        }
    }
}