package Test_1;

import java.util.Arrays;

public class ArrayProgram {
	public static void main(String[] args) {
		int arr[]= {0,0,2,0,0,2,2,2,2,0};
		int newArr[]=new int[arr.length];
		//[1,0,1,0,1,0,1,0]
		int num=0;
		for(int obj:arr) {
			if(obj!=0) {
				num=obj;
				break;
			}
		}
		int count=0;
		for(int a:arr) {
			if(count%2==0) {
				newArr[count]=num;
			}
			count++;
		}
		System.out.println(Arrays.toString(newArr));
	}

}
