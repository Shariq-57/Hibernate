import java.util.Scanner;

public class FirstNonRepeating_2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter string : ");
		String a = sc.nextLine();
		
		for(int i=0; i<a.length(); i++) {
			boolean flag = true;
			for(int j=0; j<a.length(); j++) {
				if(i != j && a.charAt(i) == a.charAt(j)) {
					flag = false;
					break;
				}
			}
			if(flag) {
				System.out.println(a.charAt(i));
				return ;
			}
		}
		System.out.println("$");
	}

}
