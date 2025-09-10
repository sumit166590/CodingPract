package Test_1;

public class ArmstrongNumber {
	public static void main(String[] args) {
		int num=153;
		int rem=0;
		int sum=0;
		int temp=num;
		
		while(temp>0) {
			rem=temp%10;
			sum += (rem*rem*rem);
			temp=temp/10;
			
		}
		if (sum==num) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
		
	}

}
