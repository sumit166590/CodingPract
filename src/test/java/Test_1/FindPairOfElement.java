package Test_1;

import java.util.HashMap;

public class FindPairOfElement {
	public static void main(String[] args) {
		int [] a= {1,2,3,4,6,7,8,9};
		HashMap<Integer,Integer>map=new HashMap<Integer,Integer>();
		for(int i=0;i<a.length-1;i++) {
			for(int j=i+1;j<a.length;j++) {
				if((a[i]+a[j])==10) {
					map.put(a[i], a[j]);
				}
			}
		}
		System.out.println(map);
	}

}
