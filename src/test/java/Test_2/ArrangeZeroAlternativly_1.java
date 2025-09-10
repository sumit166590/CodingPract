package Test_2;

import java.util.Arrays;

public class ArrangeZeroAlternativly_1 {
	public static void main(String[] args) {
		int arr[]= {0,2,2,0,0,2,2,2,2};
		int num=0;
		for(int obj:arr) {
			if (obj!=0) {
				num=obj;
				break;
			}
		}
		for(int i=0;i<arr.length-1;i++) {
			if(i%2==0) {
				arr[i]=num;
			}else {
				arr[i]=0;
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
