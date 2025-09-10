package Test_1;

import java.util.ArrayList;
import java.util.Collections;

public class CompareTwoList {
	public static void main(String[] args) {
		ArrayList<Integer>al1=new ArrayList<Integer>();
		ArrayList<Integer>al2=new ArrayList<Integer>();
		al1.add(3);
		al1.add(4);
		al1.add(5);
		al1.add(6);

		al2.add(5);
		al2.add(4);
		al2.add(3);
		al2.add(6);
		
		Collections.sort(al1);
		Collections.sort(al2);

		if(al1.equals(al2))	{
			System.out.println("equal");
		}else {
			System.out.println("not equal");
		}
	}

}
