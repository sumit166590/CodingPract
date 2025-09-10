package Test_1;

import java.util.HashSet;
import java.util.Set;

public class FindTwoMissingFromArray {
	public static void main(String [] args) {
		int arr[]= {5,6,10};
		int start=arr[0];
		int end=arr[arr.length-1];

		Set<Integer>set=new HashSet<Integer>();
		for(int i=start;i<end;i++) {
			set.add(i);
		}
		for(int i=0;i<arr.length;i++) {
			if(set.contains(arr[i])) {
				set.remove(arr[i]);
			}
		}
		if(!set.isEmpty()) {
			for(Integer missingNumber:set) {
				System.out.println("missing number = "+missingNumber);
			}
		}
	}
}
