import java.util.Scanner;

public class SearchElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		System.out.println("enter size of the array 1: ");
		int find = sc.nextInt();

		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		SearchElement(arr, find);

	}
	
	public static void SearchElement(int[]arr, int find) {
		boolean flag = false;
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == find) {
				System.out.println("element found!!! ");
				flag = true;
			}
		}
        if(flag == false)
		System.out.println("sorry not found ****");
	}
}
