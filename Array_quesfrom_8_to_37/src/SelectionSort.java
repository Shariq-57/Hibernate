import java.util.*;

public class SelectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of the array:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i=0; i<arr.length; i++) {
        	int minIdx=i;
        	for(int j=i+1; j<arr.length-1; j++) {
        		if(arr[j]<arr[minIdx]) {
        			minIdx=j;
        		}
        	}
        	int temp = arr[i];
        	arr[i] = arr[minIdx];
        	arr[minIdx] = temp;
        }
        for(int i=0; i<arr.length; i++) {
        	System.out.println(arr[i]);
        }
    }
}
