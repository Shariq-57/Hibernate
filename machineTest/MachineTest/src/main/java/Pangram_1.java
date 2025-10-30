import java.util.Arrays;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Pangram_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter string : ");
		String a = sc.nextLine();
		
		a = a.replaceAll("\\s+", " ").trim().toLowerCase();
		
		boolean[] AtoZ = new boolean[26];
		
		for(int i=0; i<a.length(); i++) {
			if(a.charAt(i) >= 'a' && a.charAt(i) <= 'z')
				AtoZ[(a.charAt(i)) - 'a'] = true;
		}
		for(boolean val:AtoZ) {
			if(val == false) {
				System.out.println("false");
				return;
			}
		}
		System.out.println("true");
	}
}
