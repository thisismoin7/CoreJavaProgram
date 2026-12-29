package Array;

public class ArrayHw3 {

    public static void main(String[] args) {

        char[] alphabet = new char[26];

        int vowels = 0;
        int consonants = 0;


        for(int i = 0; i < alphabet.length; i++) {

            alphabet[i] = (char)('A' + i);

        }

    
        System.out.println("Alphabets from A to Z:");

        for(int i = 0; i < alphabet.length; i++) {

            System.out.print(alphabet[i] + " ");

        }

        
        for(int i = 0; i < alphabet.length; i++) {

            if(alphabet[i] == 'A' || alphabet[i] == 'E' ||
               alphabet[i] == 'I' || alphabet[i] == 'O' ||
               alphabet[i] == 'U') {

                vowels++;

            } else {

                consonants++;

            }
        }

        System.out.println("\n\nTotal Vowels: " + vowels);

        System.out.println("Total Consonants: " + consonants);

    }
}