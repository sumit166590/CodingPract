package Test_1;

import java.util.ArrayList;
import java.util.Collections;

public class AddTwoListAndMergeAndSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>list1=new ArrayList<String>();
		ArrayList<String>list2=new ArrayList<String>();

		list1.add("pune");
		list1.add("mumbai");
		list1.add("thane");

		list2.add("satara");
		list2.add("sangli");
		list2.add("kolhapur");

		list1.addAll(list2);
		Collections.sort(list1);
		
		System.out.println(list1);
		

	}

}
