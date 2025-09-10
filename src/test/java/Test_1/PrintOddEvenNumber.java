package Test_1;

public class PrintOddEvenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] num= {1,2,3,4,5,6,7,8};
		for(int i:num) {
			if(i%2!=0) {
				System.out.println("odd number = "+i);
			}else {
				System.out.println("even number = "+i);			}
		}

	}

}
