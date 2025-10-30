	import java.util.Scanner;
public class CommonElements {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter size of the array 1: ");
			int size1 = sc.nextInt();
			
			System.out.println("enter size of the array 2: ");
			int size2 = sc.nextInt();
			
			System.out.println("enter size of the array 3: ");
			int size3 = sc.nextInt();
			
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
			
			int[] arr3 = new int[size3];
			System.out.println("enter elements");
			for(int i=0; i<arr3.length; i++) {
				arr3[i] = sc.nextInt();
			} 
			
			CommonElements(arr1, arr2, arr3);
		}
		
		public static void CommonElements(int[] arr1, int[] arr2, int[] arr3) {
			int i=0,j=0,k=0;
			Integer lastVal = null;
			while(i<arr1.length && j<arr2.length && k<arr3.length) {
				if(arr1[i] == arr2[j] && arr2[j] == arr3[k]) {
					if(lastVal == null || lastVal != arr1[i]) {
						System.out.println(arr1[i]);
						lastVal = arr1[i];
					}
					i++;j++;k++;
				}
				else if(arr1[i]<arr2[j]) i++;
				else if(arr2[j]<arr3[k]) j++;
				else k++;
			}
		}
		
	}
