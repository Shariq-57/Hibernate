import java.util.Scanner;

public class SubArrayEqualSum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		} 
		System.out.println("inter sum : ");
		int s = sc.nextInt(); 
		
		for(int i=0; i<arr.length; i++) {
			int sum = 0;
			for(int j=i; j<arr.length; j++) {
				if(s == arr[j]+sum) {
					System.out.println((i+1)+" to "+(j+1));
					return ;
				} else sum +=arr[j];
			}
		}
		System.out.println("sum is not there ");
	}
}
