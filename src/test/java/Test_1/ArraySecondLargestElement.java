package Test_1;

import java.util.Arrays;

public class ArraySecondLargestElement {
	public static void main(String[] args) {
		int[]a= {3,7,1,4,5,4,2,8};
		int[] temp=new int[a.length];
		int []temp1 = null;
		int count=0;
		Arrays.sort(a);
		for(int i=0;i<a.length-1;i++) {
			if(a[i]!=a[i+1]) {
				temp[count]=a[i];
				count++;
			}
		}
		temp[count]=a[a.length-1];
		int zeroCount=0;
		for(int t:temp) {
			if(t==0) {
				zeroCount++;
			}
		}
		if(zeroCount>0) {
			temp1=new int[temp.length-zeroCount];
			for(int i=0;i<temp1.length-1;i++) {
				temp1[i]=temp[i];
			}
		}
		
		
		int secondlargest=temp1[temp1.length-2];
		System.out.println(secondlargest);
	}

}
