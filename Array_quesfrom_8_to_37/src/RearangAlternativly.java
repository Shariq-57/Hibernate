import java.util.Scanner;

public class RearangAlternativly {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array 1: ");
		int size1 = sc.nextInt();
		
		int[] arr = new int[size1];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		
		int[] RearangAlternativly = RearangAlternativly(arr);
		for(int i=0; i<size1; i++) {
			System.out.println(RearangAlternativly[i]);
		}		
	}
	public static int[] RearangAlternativly(int[] arr) {
		int sizeP=0,sizeN=0;

		for(int i=0; i<arr.length; i++) {
          if(arr[i] > 0) {
        	  sizeP++;
          } else {
        	  sizeN++;
          }
		}
		int[] pos = new int[sizeP];
		int[] neg = new int[sizeN];
		
        int p1 = 0, n1 = 0;
        for (int num : arr) {
            if (num >= 0) pos[p1++] = num;
            else neg[n1++] = num;
        }
		
        int p = 0, n = 0 , i=0;
        while(p<pos.length && n <neg.length) {
        	arr[i++] = pos[p++];
        	arr[i++] = neg[n++];
        }
        while(p<pos.length) {
        	arr[i++] = pos[p++];
        }
        
        while(n<neg.length) {
        	arr[i++] = neg[n++];
        }
        return arr;
	}
}
