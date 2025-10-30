package test.infobeans.ajaysir.JavaMachineTest;

import java.util.Scanner;

public class FirstNonRepeting {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of array : ");
		int size = sc.nextInt();
		
		System.out.println("enter array elements : ");
		int[] arr = new int[size];
		
		for(int i=0; i<size; i++) {
			arr[i] = sc.nextInt();
		}

		for(int i=0; i<size; i++) {
			int flag = 0;
			for(int j=i+1; j<size; j++) {
				if(i !=j && arr[i] == arr[j]) {
					flag = 1;
					break;
				} else flag = 0;
			}
			if(flag == 0) { 
				System.out.println(arr[i]);
				return;		
			}
		}
		System.out.println("0");
	}

}
