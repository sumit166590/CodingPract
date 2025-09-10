package Test_2;

import java.util.Arrays;

public class Anagram_2 {
	public static void main(String[] args) {
		String s1="java";
		String s2="aajv";
		
		char[]c1=s1.toCharArray();
		char[]c2=s2.toCharArray();
		
		if(s1.length()==s2.length()) {
			for(int i=0;i<c1.length-1;i++) {
				for(int j=i+1;j<c1.length;j++) {
					if((int)c1[i]>(int)c1[j]) {
						char temp1=c1[i];
						c1[i]=c1[j];
						c1[j]=temp1;
					}
				}
				
			}
			for(int i=0;i<c2.length-1;i++) {
				for(int j=i+1;j<c2.length;j++) {
					if((int)c2[i]>(int)c2[j]) {
						char temp1=c2[i];
						c2[i]=c2[j];
						c2[j]=temp1;
					}
				}
				
			}
			

		}else {
			System.out.println(false);
		}

		System.out.println(Arrays.equals(c1, c2));
	}

}
