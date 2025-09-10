package Test_1;

public class RemoveSpecialCharacterFromString {
	public static void main(String[] args) {
		String s="sumit-shinde@123gmail.com";
		s=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);
	}

}
