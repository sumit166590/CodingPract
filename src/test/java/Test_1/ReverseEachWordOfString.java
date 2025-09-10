package Test_1;

public class ReverseEachWordOfString {
	public static void main(String[] args) {
		String str="Sumit Rajendr Ramchandra Shinde";
		String revWord="";
		String s="";
		String[]arr=str.split(" ");
		for(int i=0;i<arr.length;i++) {
			for(int j=arr[i].length()-1;j>=0;j--) {
				if(i!=2) {
				revWord=revWord+arr[i].charAt(j);
				}else {
					revWord=arr[i];
				}
			}
			s=s+revWord+" ";
			revWord="";
		}
		s=s.trim();
		System.out.println(s);
	}

}
