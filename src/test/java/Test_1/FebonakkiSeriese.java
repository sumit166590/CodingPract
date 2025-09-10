package Test_1;

public class FebonakkiSeriese {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=0,b=1,c=1;
		int count=1;
		while(count <10) {
			a=b;
			b=c;
			c=a+b;
			System.out.println(c);
			count ++;
		}

	}

}
