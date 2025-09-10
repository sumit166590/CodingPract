package Test_2;

import java.util.Arrays;

public class ArrangeElementsInsdeArrays {
	public static void main(String[] args) {
		int [] ar= {0,0,0,2,2,0,0,2};
		int zeroCount=0;
		int nonZeroCount=0;
		int zeroCount1=0;
		int nonZeroCount1=0;
		int count=0;
		int count1=0;
		int count2=0;
		for(int obj1:ar) {
			if(obj1==0) {
				zeroCount++;
			}else {
				nonZeroCount++;
			}
		}
		int[]zeroArr =new int[zeroCount];
		int[]nonZeroCountArr=new int[nonZeroCount];

		for(int i=0;i<nonZeroCount;i++) {
			if(ar[i]!=0) {
				nonZeroCountArr[nonZeroCount1]=ar[i];
				nonZeroCount1++;
			}else {
				zeroArr[zeroCount1]=ar[i];
				zeroCount1++;
			}
		}
		for(int i=0;i<ar.length;i++) {
			if(nonZeroCount1>zeroCount1) {
				if(count1<nonZeroCount) {
				ar[count]=nonZeroCountArr[count1];
				count1++;
				}
				if(count2<zeroCount)
				count++;
				ar[count2]=nonZeroCountArr[count2];
				count2++;
				count++;
			}
		}
		System.out.println(Arrays.toString(ar));
	}

}
