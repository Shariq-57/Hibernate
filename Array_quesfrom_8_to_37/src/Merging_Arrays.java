
//30. Suppose A, B, C are arrays of integers of size M, N, and M + N respectively. The numbers in array A appear in ascending order while the numbers in array B appear in descending order. Write a java progtam to produce third array C by merging arrays A and B in ascending order.

import java.util.Scanner;

public class Merging_Arrays {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		System.out.println("enter size of the array 2: ");
		int size2 = sc.nextInt();

		int[] A = new int[size1];
		System.out.println("enter elements in accending order :");
		for (int i = 0; i < A.length; i++) {
			A[i] = sc.nextInt();
		}

		int[] B = new int[size2];
		System.out.println("enter elements in desecding order : ");
		for (int i = 0; i < B.length; i++) {
			B[i] = sc.nextInt();
		}
		int[] C = Merging_Arrays(A, B);
		for (int val : C) {
			System.out.println(val);
		}
	}

	public static int[] Merging_Arrays(int[] A, int[] B) {
		int m = A.length, n = B.length;
		int start = 0, end = B.length-1;
		int[] C = new int[m + n];

		while (start < end) {
			int temp = B[start];
			B[start] = B[end];
			B[end] = temp;
			start++;
			end--;
		}
		int i = 0, j = 0, k = 0;
		while (i < m && j < n) {
			if (A[i] < B[j]) {
				C[k++] = A[i++];
			} else {
				C[k++] = B[j++];
			}
		}
		
		while(i<m) {
			C[k++] = A[i++];
		}
		
		while(j<n) {
			C[k++] = B[j++];
		}
		

		return C;
	}
}
