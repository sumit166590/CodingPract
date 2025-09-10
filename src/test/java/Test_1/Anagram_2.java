package Test_1;

import java.util.Arrays;

public class Anagram_2 {
	public static void main(String[] args) {
		String s1="jjva";
		String s2="vaja";

		char[]a1=s1.toCharArray();
		char[]a2=s2.toCharArray();

		boolean b=false;
		if(s1.length()==s2.length()) {
			for(int i=0;i<s1.length();i++) {
				for(int j=0;j<s1.length()-i-1;j++) {
					if((int)a1[j]>(int)a1[j+1]) {
						char temp=a1[j];
						a1[j]=a1[j+1];
						a1[j+1]=temp;
					}
				}
			}
			for(int i=0;i<s1.length();i++) {
				for(int j=0;j<s1.length()-i-1;j++) {
					if((int)a2[j]>(int)a2[j+1]) {
						char temp=a2[j];
						a2[j]=a2[j+1];
						a2[j+1]=temp;
					}
				}
			}
			System.out.println(Arrays.toString(a1));
			System.out.println(Arrays.toString(a2));
			for(int i=0;i<a1.length;i++) {
				if(a1[i]!=a2[i]) {
					System.out.println("not anagram");
				}

			}

		}else {
			System.out.println("not anagram");
			System.out.println("not anagram");

		}
	}

}
