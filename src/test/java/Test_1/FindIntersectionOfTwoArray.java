package Test_1;

import java.util.ArrayList;
import java.util.HashSet;

public class FindIntersectionOfTwoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a1= {3,5,6,8,9};
		int [] a2= {4,5,7,8,10,11};
		
		ArrayList<Integer>list=new ArrayList<Integer>();
		HashSet<Integer>set=new HashSet<Integer>();
		
		for(int i=0;i<a1.length;i++) {
			set.add(a1[i]);
		}
		for(int obj:a2) {
			if(set.contains(obj)) {
				list.add(obj);
				set.remove(obj);
			}
		}
		System.out.println(list);

	}

}
