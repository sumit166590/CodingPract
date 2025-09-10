package Test_1;

public class IsBinaryNumber {
	public static void main(String[] args) {
		int num=11002;
		boolean isNumberBinary=true;
		String snum=String.valueOf(num);
		for(int i=0;i<snum.length();i++) {
			if(snum.charAt(i)!='0' &&snum.charAt(i)!='1') {
				isNumberBinary=false;
				break;
			}
		}
		System.out.println(isNumberBinary);
	}

}
