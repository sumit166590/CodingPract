package Test_1;

public class FindAllDigitInNumberAreSame {
	public static void main(String[] args) {
		int num=773777;
		boolean isAllSame=false;
		int lastDigit=num%10;
		int currentDigit=0;
		while(num>0) {
			
			currentDigit=num%10;
			if(lastDigit!=currentDigit) {
				isAllSame=false;
				break;
			}else {
				isAllSame=true;
			}
			num=num/10;
		}
		System.out.println("is All Same = "+isAllSame);
	}

}
