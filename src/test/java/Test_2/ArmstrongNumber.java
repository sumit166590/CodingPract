package Test_2;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=153;
		int sum=0;
		int tem=num;
		int rem=0;
		while(tem>0) {
			rem=tem%10;
			sum=sum+(rem*rem*rem);
			tem=tem/10;
		}
		System.out.println(sum);
	}

}
