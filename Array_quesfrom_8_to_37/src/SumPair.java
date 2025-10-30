import java.util.Scanner;

public class SumPair {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		System.out.println("enter k: ");
		int k = sc.nextInt();
		
		int[] arr1 = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr1.length; i++) {
			arr1[i] = sc.nextInt();
		}   
		
		int SumPair = SumPair(arr1, k);
			System.out.println(SumPair);
	}
	
	public static int SumPair(int[] arr1, int k) {
		int count=0;
		for(int i=0; i<arr1.length-1; i++) {
           for(int j=i+1; j<arr1.length; j++) {
        	   if(arr1[i]+arr1[j] == k) {
        		   count++;
        	   }
           }
		}			
		return count;
	}
	
}

