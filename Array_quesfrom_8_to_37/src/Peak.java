import java.util.Scanner;

public class Peak {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = {12,34,56,43,21,45};
		int p = sc.nextInt();
		
		if(p==0 && arr[0] > arr[1]) {
		 System.out.println("1");
		} 
		else if(p==arr.length-1  && arr[p] > arr[p-1]) {
			 System.out.println("1");
		} else if(arr[p] > arr[p-1] && arr[p] > arr[p+1]) {
			 System.out.println("1");
		} else System.out.println("0");
	}
	}

