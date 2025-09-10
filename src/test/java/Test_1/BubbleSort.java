package Test_1;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[]a= {3,7,1,9,5,4,2,8};

		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
	}

}
