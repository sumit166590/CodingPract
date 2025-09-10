package Test_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListToArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>list=new ArrayList<>();
		list.add("new1");
		list.add("new2");
		list.add("new3");
		list.add("new4");
		String[]a=list.toArray(new String[list.size()]);
		List<String>l=Arrays.asList(a);

	}

}
