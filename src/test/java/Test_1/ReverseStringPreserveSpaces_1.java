package Test_1;

import java.util.Iterator;

public class ReverseStringPreserveSpaces_1 {
	public static void main(String[] args) {
		String str="hell  o wo  r d";
		int j=str.length()-1;
		char[]ch=str.toCharArray();
		char[]ch1=new char[ch.length];
		for(int i=0;i<str.length()-1;i++) {
			if(ch[i]==' ') {
				ch1[i]=ch[i];
			}

		}
		for(int i=0;i<str.length();i++) {
			if(ch[i]!=' ') {
				while(ch[j]==' ') {
					j--;
				}
				ch1[i]=ch[j];
				j--;

			}

		}
		System.out.println(new String(ch1));
	}
}
