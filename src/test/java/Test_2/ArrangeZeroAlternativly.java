package Test_2;

public class ArrangeZeroAlternativly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {0,0,1,0,0,1,1,1,1,0};
		int []temp=new int[arr.length];
		int length=arr.length;
		for(int i=0;i<length;i++) {
			while(hasNonZero(arr)) {
				if(i%2!=0) {

				
				}
			}
		}
	}
	public static boolean hasNonZero(int[] ar) {
		boolean hasNonZeroValue=false;
		for(int i=0;i<ar.length;i++) {
			if(ar[i]!=0) {
				hasNonZeroValue=true;
			}else {
				hasNonZeroValue=false;
			}
		}
		return hasNonZeroValue;

	}

}
