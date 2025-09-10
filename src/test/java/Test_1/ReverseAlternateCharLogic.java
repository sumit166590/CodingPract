package Test_1;

public class ReverseAlternateCharLogic {

	public static void main(String[] args) {
		String s = "Sumit Siddharth Pratik Soham";//
		String[] ss = s.split(" ");
		String newString="";
		String reverseWord="";
		for(int i=0;i<ss.length;i++)
		{
			if(i%2==0) {
				for(int j=ss[i].length()-1;j>=0;j--) {
					reverseWord=reverseWord+ss[i].charAt(j);

				}}else {
					reverseWord=ss[i];
				}

			newString=newString+reverseWord+ " ";
			reverseWord="";

		}
		System.out.println(newString.trim());
	}

}
