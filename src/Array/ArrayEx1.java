package Array;
import java.util.Arrays;

public class ArrayEx1 {

	public static void main(String[] args) {
		int arr[]= {10,30,20,50,40,60};
		int sum =0;
		System.out.println(arr[4]);
		System.out.println(arr[5]);
		
		int result=arr[4]+arr[5];
		System.out.println("The sum Is"+result);
		
		System.out.println("using For loop");
		
		for(int i =0; i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		System.out.println("Using for each loop");
		
		for(int data:arr) {
			System.out.println(data);
			
		}
		for(int i =0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println("The sum Is "+sum);
		
		Arrays.sort(arr);
		System.out.println("After Sorted!!");
		for(int data:arr) {
			System.out.println(data);
		}
	}

}
