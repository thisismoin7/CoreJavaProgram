package Array;
import java.util.Scanner;
public class ArrayHw2 {
	

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		  String names []= new String[5];
		  int sum =0;
		  System.out.println("Enter 5 Students names:");
		  
		  for (int i=0;i<names.length;i++) {
			 System.out.println("Enter names"+(i+1));
			 names[i] = sc.nextLine();
			
		  }
		  System.out.println("\n----Student Details ----");
		  
		  for(int i=0;i<names.length;i++) {
			  System.out.println("Index:"+i+"| Student Name: " + names[i]);
		  }
		  sc.close();
	}

}
