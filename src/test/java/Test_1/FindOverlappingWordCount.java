package Test_1;

public class FindOverlappingWordCount {
	public static void main(String[] args) {
		String str="smshcsmshbchdssmsewbcsmshh";
		String target="sms";
		int count=0;
		boolean match=true;
		
		for(int i=0;i<str.length()-target.length();i++) {
			match=true;
			for(int j=0;j<target.length();j++) {
				if(str.charAt(i+j)!=target.charAt(j)) {
					match=false;
					break;
				}
			}
			if(match) {
				count++;
			}
		}System.out.println("couunt ="+count);
	}

}
