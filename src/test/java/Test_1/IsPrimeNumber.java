package Test_1;

public class IsPrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=33;
		System.out.println(isPrime(num));
		}
	public static boolean isPrime(int num) {
		boolean b=true;
		if(num==0||num==1) {
			b=false;
		}else if(num==2) {
			b=true;
		}else {
			for(int i=2;i<num/2;i++) {
				if(num%i==0) {
					b=false;
					break;
				}
			}
		}
		return b;

	}

}
