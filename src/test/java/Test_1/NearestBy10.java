package Test_1;

public class NearestBy10 {
	public static void main(String[] args) {
		//nearest divisible 10
		int a=347;
		int rem=a%10;
		int nearestValue;
		if(rem>=5) {
			nearestValue=a+(10-rem);
		}else {
			nearestValue=a-rem;
		}
		System.out.println("nearest divisible by 10 = " +nearestValue);
		
	}

}
