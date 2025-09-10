package Test_2;

import java.util.Scanner;

public class String_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] data={"name=sneha","age=32","address=pune"};
		Scanner scn=new Scanner(System.in);
		String input=scn.nextLine();
		for(String obj:data) {
			if(obj.contains(input)) {
				System.out.println(obj.split("=")[1]);
				break;
			}
		}

	}

}
