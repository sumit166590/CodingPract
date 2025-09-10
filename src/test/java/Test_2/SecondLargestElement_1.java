package Test_2;

public class SecondLargestElement_1 {
	public static void main(String[] args) {
		int [] arr= {3,5,7,5,2,67,0,6};
		int firstHighest=arr[0];
		int secondHighest=arr[0];
		int thirdHighest=arr[0];
		for(int obj:arr) {
			if(obj>firstHighest) {
				firstHighest=obj;
			}
		}
		for(int obj:arr) {
			if(obj>secondHighest && obj!=firstHighest) {
				secondHighest=obj;
			}
		}
		for(int obj:arr) {
			if(obj>thirdHighest && obj!=firstHighest && obj!=secondHighest) {
				thirdHighest=obj;
			}
		}
		System.out.println(firstHighest);
		System.out.println(secondHighest);
		System.out.println(thirdHighest);

	}

}
