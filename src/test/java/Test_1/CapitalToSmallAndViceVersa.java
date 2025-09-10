package Test_1;

public class CapitalToSmallAndViceVersa {
	public static void main(String[] args) {
		
		//a-z=65-90|| A-Z=97-122
		String s="Sumit Shinde";
		char[]ch=s.toCharArray();

		for(int i=0;i<ch.length;i++) {
			if(ch[i]!=' ') {
			if((int)(ch[i])<=90) {
				ch[i]=(char)((int)ch[i]+32);
			}else {
				ch[i]=(char)((int)ch[i]-32);
			}
		}}
		System.out.println(new String(ch));
	}
}
