package Test_1;

public class SmallToCapitalAndCapitalToSmall {
	public static void main(String[] args) {
		String s="Sumit Shinde";
		char[]ch=s.toCharArray();
		for(int i=0;i<s.length();i++) {
			if(Character.isUpperCase(ch[i])) {
				ch[i]=(char)((int)ch[i]+32);
			}else {
				ch[i]=(char)((int)ch[i]-32);
			}
		}
		System.out.println(new String(ch));
	}

}
