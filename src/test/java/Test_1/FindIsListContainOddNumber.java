package Test_1;

import java.util.ArrayList;

public class FindIsListContainOddNumber {
	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList<Integer>();
		list.add(4);
		list.add(2);
//		list.add(9);
		list.add(6);
		list.add(10);
		
	for(Integer i:list) {
		if(i%2!=0) {
			System.out.println("contain odd number");
			break;
		}
	}
	}
}
