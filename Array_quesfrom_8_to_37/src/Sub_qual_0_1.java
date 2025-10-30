import java.util.Scanner;

public class Sub_qual_0_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}  
		int count = 0;
		for(int i=0; i<arr.length; i++) {
			if (arr[i] == 0) {
				arr[i] = -1;
			}
		}
		for(int i=0; i<arr.length; i++) {
			int sum =0;
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]+( arr[j] + sum)  == 0) {
					count++;				
				} else {
					sum +=arr[j];
				}
			}
		}
		System.out.println(count);
		
	}

}
