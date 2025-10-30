import java.util.Scanner;

public class Count0or1SubArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int Count0or1SubArray = Count0or1SubArray(arr);
			System.out.println(Count0or1SubArray);
		
	}
	public static int Count0or1SubArray(int[] arr) {
		int result=0;
        for(int i=0; i<arr.length; i++) { 
        	int count0=0, count1=0;
        	for(int j=i; j<arr.length; j++) {
                if(arr[j] == 0) count0++;
                else count1++;
            	if(count0 == count1) result++;

        	}
        }
        return result;
 
	}
}
