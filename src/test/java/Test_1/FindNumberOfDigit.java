package Test_1;

public class FindNumberOfDigit {
	public static void main(String[]args)
	{
		System.out.println(String.valueOf(numberOfDigit(256)));
	}
	public static int numberOfDigit(int num)
	{
		int count=0;
		while(num>0)
		{
			num=num/10;
			
			count ++;
		}
		return count;
	}
}
