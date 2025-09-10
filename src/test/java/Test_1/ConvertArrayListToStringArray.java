package Test_1;

import java.util.ArrayList;
import java.util.Arrays;

public class ConvertArrayListToStringArray {
	public static void main(String[] args) {
		ArrayList <String> list=new ArrayList<String>();
		list.add("java");
		list.add("sel");
		list.add("testNG");
		list.add("restAPI");
		
		String [] as=list.toArray(new String[list.size()]);
		System.out.println(Arrays.toString(as));
	}

}
