package Test_1;

public class FindVowelsCount {
	public static void main(String[] args) {
		String s="asumit";
		int vCount=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='a' ||s.charAt(i)=='e' || s.charAt(i)=='o' ||s.charAt(i)=='i' ||s.charAt(i)=='u' )
				vCount++;
		}
		System.out.println(vCount);
	}

}
