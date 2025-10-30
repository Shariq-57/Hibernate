import java.util.Scanner;

public class Union_Count {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		System.out.println("enter size of the array 2: ");
		int size2 = sc.nextInt();
		
		int[] arr1 = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr1.length; i++) {
			arr1[i] = sc.nextInt();
		}   
		
		int[] arr2 = new int[size2];
		System.out.println("enter elements");
		for(int i=0; i<arr2.length; i++) {
			arr2[i] = sc.nextInt();
		} 
		
		int unionCount = unionCount(arr1, arr2);
			System.out.println(unionCount);
	}
	
	public static int unionCount(int[] arr1, int[] arr2) {
		int count=0;
		for(int i=0; i<arr1.length; i++) {
			for(int j=0; j<arr2.length; j++) {
				if(arr1[i] == arr2[j]) {
					count++;
				}
			}
		}	
		
		return (arr1.length + (arr2.length - count));
	}
	
}
