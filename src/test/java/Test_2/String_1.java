package Test_2;

import java.util.HashMap;
import java.util.Scanner;

public class String_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] data={"name=sneha","age=32","address=pune"};
		HashMap<String,String>map=new HashMap<>();
		
		//String[] data={"name=sneha","age=32","address=pune"};
		for(int i=0;i<data.length;i++) {
			map.put(data[i].split("=")[0],data[i].split("=")[1]);
			
		}
		Scanner scn=new Scanner(System.in);
		String input=scn.nextLine();
		System.out.println(map.get(input));
		

		
			
	}

}
