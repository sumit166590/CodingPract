package Test_1;

public class RightMostDigitInString {
	//i buy 3 banana, 2 apple, 3 cucumber , 4 carrot then ans will be 4 , if string dont have num then should return -1
	public static void main(String [] args) {
		System.out.println(rightMostDigitInString("i buy 3 banana, 2 apple, 3 cucumber , 4 carrot"));
	}
	public static int rightMostDigitInString(String str) {
		if(str==null||str.equals("")) {
			return -1;
		}
		for(int i=str.length()-1; i>=0;i--) {
			char ch=str.charAt(i);
			if (Character.isDigit(ch)) {
				return Character.getNumericValue(ch);
			}
		}



		return 0;

	}
}
