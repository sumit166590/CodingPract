package Test_1;

public class ArraySecondLargest_1 {
	public static void main(String[] args) {
		int[]a= {3,7,1,9,5,4,2,8};
		int firstHighest=0;
		int secondHighest=a[0];
		for(int obj:a) {
			if(obj>firstHighest) {
				firstHighest=obj;
			}
		}
		for(int obj:a) {
			if(obj>secondHighest && obj!=firstHighest) {
				secondHighest=obj;
			}


		}
		System.out.println(firstHighest);
		System.out.println(secondHighest);


	}}
