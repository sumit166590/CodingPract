package Test_1;

public class FindLastDigitOfNumber {
	public static void main(String[]args) 
	{
		System.out.println(lastNumber(1234));
	}
	public static int lastNumber(int num)
	
	{
		if(num<0) {
			return 0;
		}
		return num%10;
	}

}
