import java.util.ArrayList;
import java.util.List;

public class union_Intersaction {
	public static void main(String[] args) {
		int[] m = {1,2,3,4,5};
		int[] n = {1,2,3};
		
		List<Integer> union = new ArrayList<Integer>();
		List<Integer> intersaction = new ArrayList<Integer>();
		
		int i=0,j=0;
		while(i<m.length && j<n.length) {
			if(m[i] < n[j]) {
				if(union.isEmpty() || union.get(union.size()-1) != m[i]) {
					union.add(m[i]);
					i++;
				}
			}
			else if(m[i] > n[j]) {
				if(union.isEmpty() || union.get(union.size()-1) != n[j]) {
					union.add(n[j]);
					j++;
				}
			}
			else {
				if(union.isEmpty() || union.get(union.size()-1) != m[i]) {
					union.add(m[i]);
				}
				if(intersaction.isEmpty() || intersaction.get(intersaction.size()-1) != m[i]) {
					intersaction.add(m[i]);
					i++;
					j++;
				}
			}
		}
		while(i<m.length) {
			if(union.isEmpty() || union.get(union.size()-1) != m[i]) {
				union.add(m[i]);
				i++;
			}
		}
		while(j<n.length) {
			if(union.isEmpty() || union.get(union.size()-1) != n[j]) {
				union.add(n[j]);
				j++;
			}
		}
		
		System.out.println("Union "+ union);
		System.out.println("Intersaction "+ intersaction);
	}
}
