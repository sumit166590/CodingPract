package Test_1;

public class FindUniqNumberFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {1,2,2,3,3,4,5,5};
		for(int i=0;i<arr.length-1;i++) {
			int count=1;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count ==2) {
				System.out.println("unique number = "+arr[i]);
				count=1;
			}

		}

	}

}
