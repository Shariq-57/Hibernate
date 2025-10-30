import java.util.Scanner;

public class BinarySearch {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array : ");
		int size = sc.nextInt();
		
		System.out.println("enter search : ");
		int search = sc.nextInt();
		
		int[] arr = new int[size];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		int BinarySearch = BinarySearch(arr, search);
			System.out.println(BinarySearch);
	}
	
	public static int BinarySearch( int[] arr, int search) {
		int start=0,end=arr.length-1;
		int mid = start + (end-start)/2;
		while(start<=end) {
			if(arr[mid] == search) {
				return 1;
			} else if(arr[mid]<search) {
				start = mid+1;
			} else end = mid-1;
			
			start++;
			end--;			
		}	
        return -1;
	}
}
