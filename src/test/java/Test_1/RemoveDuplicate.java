package Test_1;

import java.util.Arrays;

public class RemoveDuplicate {
	public static void main(String[] args) {
		int [] num = {3,5,7,6,4,3,7};
		int [] temp=new int[num.length];
			int count=0;	
		for(int i=1;i<num.length;i++) {
			for(int j=0;j<num.length-i;j++) {
				if(num[j]>num[j+1]) {
					int tem=num[j];
					num[j]=num[j+1];
					num[j+1]=tem;
				}
			}
		}
		
		for(int i=0;i<num.length-1;i++) {
			if(num[i]!=num[i+1]) {
				temp[count]=num[i];
				count++;
			}
		}
		temp[count]=num[num.length-1];
		System.out.println(Arrays.toString(temp));
		
	}

}
