package Test_1;

public class CapitalStartingCharOfWord {
	public static void main(String[] args) {
		String s="sumit rajendra ramchandra shinde";
		String []a=s.split(" ");
		String word="";
		String s1="";
		for(int i=0;i<a.length;i++) {
			if(i!=2) {
				 s1=a[i].substring(0,1).toUpperCase();
			}else {
				 s1=a[i].substring(0,1);
			}
			String s2=a[i].substring(1);
			String s3=s1+s2;
			word =word+s3+" ";
		}
		System.out.println(word.trim());
		
	}

}
