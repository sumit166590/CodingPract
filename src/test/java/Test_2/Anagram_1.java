package Test_2;

import java.util.Arrays;

public class Anagram_1 {
	private void maijn() {
		// TODO Auto-generated method stub
		String s1="java";
		String s2="vaja";
		
		char[]c1=s1.toCharArray();
		char[]c2=s2.toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		System.out.println(Arrays.equals(c1, c2));

	}

}
