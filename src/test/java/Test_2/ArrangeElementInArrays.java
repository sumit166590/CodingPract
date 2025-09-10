package Test_2;

import java.util.Arrays;

public class ArrangeElementInArrays {
	public static void main(String[] args) {
		int[]num= {3,3,3,0,0,0,0,3,3};
		int size=num.length;
		int []temp=new int[num.length];
		int startingNum=0;
		int endingNum=0;
		int num1=3;
		int num2=0;
		int count=0;
		int num1Counter=0;
		int num2Counter=0;
		for(int obj:num) {
			if(obj==3) {
				num1Counter++;
			}else {
				num2Counter++;
			}
		}
		for(int obj:num) {
			if(num1Counter==num2Counter ||num1Counter==(num2Counter-1)||num1Counter==(num2Counter+1)) {
				if(num1Counter>num2Counter || num1Counter==num2Counter) {
					startingNum=num1;
					endingNum=num2;
					break;
				}else {
					startingNum=num2;
					endingNum=num1;
					break;
				}
			}else {
				System.out.println("check array is incorrect");
				System.exit(0);
			}
		}
		for(int i=size-1;i>=0;i--) {
			if(i%2!=0) {
				temp[i]=endingNum;

			}else {
				temp[i]=startingNum;

			}
		}
		System.out.println(Arrays.toString(temp));
	}
	}