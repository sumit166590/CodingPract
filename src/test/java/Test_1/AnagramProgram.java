package Test_1;

import java.util.*;

public class AnagramProgram {
	public static void main(String[] args) {
		String s1="java";
		String s2="vaja";
		
		char[]a1=s1.toCharArray();
		char[]a2=s2.toCharArray();
		
		Arrays.sort(a1);
		Arrays.sort(a2);
		
	boolean b=Arrays.equals(a1, a2);
		
		System.out.println(b);

		
	}
	

}
