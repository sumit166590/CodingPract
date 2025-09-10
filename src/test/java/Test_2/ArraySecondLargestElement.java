package Test_2;

import java.util.Arrays;

public class ArraySecondLargestElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] ar= {3,1,5,9,5,4,8};
		int [] temp=new int[ar.length];
		int count=0;
		Arrays.sort(ar);
		System.out.println(Arrays.toString(ar));
		for(int i=0;i<ar.length-1;i++) {
			if(ar[i]!=ar[i+1]) {
				temp[count]=ar[i];
				count++;
			}
		}
		temp[count]=ar[ar.length-1];
		System.out.println(Arrays.toString(temp));
		int zeroCount=0;
		for(int obj:temp) {
			if(obj==0) {
				zeroCount++;
			}
		}
		System.out.println("second Highest Element = "+ temp[temp.length-2-zeroCount]);

	}

}
