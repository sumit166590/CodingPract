package Test_2;

public class AdditionInStringNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="sumit@178and@10@gmail.com12";
		int sum=0;
		String num="";
		for(int i=0;i<str.length();i++) {
			if(Character.isDigit(str.charAt(i))) {
				num=num+str.charAt(i);
			}else {
				if(num!="") {
					sum = sum + Integer.valueOf(num);
					num="";
				}
			}
		}sum=sum+Integer.valueOf(num);
		System.out.println(sum);

	}

}
