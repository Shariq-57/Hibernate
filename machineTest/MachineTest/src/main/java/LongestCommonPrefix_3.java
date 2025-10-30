import java.util.Arrays;
import java.util.Scanner;

public class LongestCommonPrefix_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter string : ");
		String a = sc.nextLine();
		
		String[] arr = a.split(" ");
		Arrays.sort(arr);
		
		String result = "";
		for(int i=0; i<arr[0].length(); i++) {
			char first = arr[0].charAt(i);
			char last = arr[arr.length-1].charAt(i);
				if(first == last) {
					result +=first;
				} else break;
		}
		if(result.length() == 0)
		System.out.println("\"\"");
		else System.out.println(result);

	}

}
