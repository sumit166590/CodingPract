package Test_1;

import java.util.Arrays;

public class ReverseStringPreserveSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="he llo wor ld";
		char[]ch=str1.toCharArray();
		int start=0;
		int j=ch.length-1;
		
		char[]ch1=new char[ch.length];
		
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==' ') {
				ch1[i]=' ';
			}
		}
		
		for(int i=0;i<ch.length;i++) {
			if(ch[i]!=' ') {
				while(ch[j]==' ') {
					j--;
				}
				ch1[j]=ch[i];
				j--;
			}
		}
		System.out.println(new String(ch1));

	}

}
