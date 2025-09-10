package Test_1;

public class FindFactorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println(fact(5));
	}
	public static int fact(int a) {
		if(a==1) {
			return 1;
		}else {
			return (a*fact(a-1));
		}
	}

}
