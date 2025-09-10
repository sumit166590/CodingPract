package Test_1;

public class UpperAndLowerCasePer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Sumit@123";
		int upp=0;
		int low=0;
		int spec=0;
		int dig=0;
		for(int i=0;i<s.length();i++) {
			if(Character.isUpperCase(s.charAt(i))) {
				upp++;
			}else if(Character.isLowerCase(s.charAt(i))) {
				low++;
			}else if(Character.isDigit(s.charAt(i))) {
				dig++;
			}else {
				spec++;
			}
		}
		double uppPer=(upp*100)/s.length();
		double lowPer=(low*100)/s.length();
		double specPer=(spec*100)/s.length();
		double digPer=(dig*100)/s.length();
		
		System.out.println("uppPer = "+uppPer);
		System.out.println("lowPer = "+lowPer);
		System.out.println("specPer = "+specPer);
		System.out.println("digPer = "+digPer);


		
	}
}
