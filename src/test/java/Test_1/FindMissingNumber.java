package Test_1;

import java.util.Arrays;

public class FindMissingNumber {
	public static void main(String[] args) {
		int [] num= {1,2,4,5,6};
		Arrays.sort(num);
		int start=num[0];
		int end=num[num.length-1];
		int expAddition=0;
		int actAddition=0;
		for(int obj:num) {
			actAddition+=obj;
		}
		for(int i=start;i<=end;i++) {
			expAddition=expAddition+i;
		}
		int missNumber=expAddition-actAddition;
		System.out.println(missNumber);
	}

}
