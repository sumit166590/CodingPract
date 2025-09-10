package Test_1;

public class IsGivenInputNumber {
	public static void main(String[] args) {
		System.out.println(isNumber("63a"));
	}
	public static boolean isNumber(String s) {
		try {
			Double.parseDouble(s);
			return true;
		}catch(Exception e) {
			return false;
		}
	}

}
