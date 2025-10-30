import java.util.Scanner;

public class ArrayPositiveNagative {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of the array : ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		System.out.println("enter elements");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}   
		int[] arrangePositiveNagative = arrangePositiveNagative(arr);
		for(int i=0; i<size; i++) {
			System.out.println(arr[i]);
		}
	}
	
	public static int[] arrangePositiveNagative( int[] arr) {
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
		
        int p = 0, n = 0;
        for (int num : arr) {
            if (num >= 0) pos[p++] = num;
            else neg[n++] = num;
        }
        
        
		for(int i=0; i<pos.length; i++) {
			arr[i] = pos[i];
		}
		for(int i=0; i<neg.length; i++) {
			arr[sizeP++] = neg[i];
		}
		return arr;
	}
}
