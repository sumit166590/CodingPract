package Test_1;

public class FindSumOfDigit {
	public static void main(String [] args)
	{
		System.out.println(sumOfDigit(1111));
	}
	public static int sumOfDigit(int num){
		int sum=0;
		int temp=num;
		int rem=0;
		while (temp>0)
		{
			rem=temp%10;
			sum=sum+rem;
			temp=num/10;
		}
		return sum;

	}
}
