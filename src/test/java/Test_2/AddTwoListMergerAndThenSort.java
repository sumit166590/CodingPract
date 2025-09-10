package Test_2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class AddTwoListMergerAndThenSort {
	public static void main(String[] args) {
		ArrayList<String>list1=new ArrayList<>();
		ArrayList<String>list2=new ArrayList<>();
		HashSet<String>set1=new HashSet<String>();
		
	list1.add("pune");
	list1.add("mumbai");
	list1.add("thane");
	list1.add("nashik");

	list2.add("solapur");
	list2.add("pune");
	list2.add("satara");
	list2.add("sangli");
	
	set1.add("pune");
	set1.add("satara");
	
	list1.addAll(list2);
	Collections.sort(list1);
	System.out.println(list1);
	
	set1.addAll(list2);
	System.out.println(set1);
	list1.addAll(set1);
	

	
		
	}

}
