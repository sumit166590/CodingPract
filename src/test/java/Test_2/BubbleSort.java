package Test_2;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[]num= {4,2,7,8,6,5,5};
		for(int i=1;i<num.length-1;i++) {
			for(int j=0;j<num.length-i;j++) {
				if(num[j]>num[j+1]) {
					int temp=num[j];
					num[j]=num[j+1];
					num[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(num));
	}

}
