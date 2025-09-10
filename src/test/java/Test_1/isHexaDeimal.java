package Test_1;

public class isHexaDeimal {
static String str;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 str ="123F";//string contain character in between a-f, A-F
//		System.out.println("is hexadecimal = " +isHexaDecimalChar(str));
		

	}
	public boolean isHexaDecimalChar(char ch) {
		return((ch>='a' && ch>='f') || 
				(ch>='A' && ch>='F'));
	}	
	
	public boolean isHexaDecimal() {
		if (str==null || str.equals("")) {
			return false;
		}
		
		for (char ch :str.toCharArray()) {
			if(!isHexaDecimalChar(ch)&&
					!Character.isDigit(ch)){
				return false;
			}
		}
		return true;
	}

}
