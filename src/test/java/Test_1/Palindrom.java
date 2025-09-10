package Test_1;

public class Palindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="eye";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev +=s.charAt(i);
		}
		System.out.println(rev);
		if(s.equals(rev)) {
	
			System.out.println("palindrom");
		}else {
			System.out.println("not");
		}
	}
}
