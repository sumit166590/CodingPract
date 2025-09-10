package Test_1;

public class AdditionInStringNumber {
	public static void main(String[] args) {
		String s="su12mi43t10";
		int sum=0;
		String sum1="";
		for(int i=0;i<s.length();i++) {
			if(Character.isDigit(s.charAt(i))) {
				sum1=sum1+s.charAt(i);
			}else {
				if(sum1!="") {
					sum+=Integer.parseInt(sum1);
					sum1="";
				}
			}
		}
		sum+=Integer.parseInt(sum1);
		System.out.println("sum in string = "+sum);
	}
}
