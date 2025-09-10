package Test_2;

public class FindWovelsInEachWord {
	public static void main(String[] args) {
		String s="i like java programming";
		String[]ar=s.split(" ");
		int count=0;
		for(int i=0;i<ar.length;i++) {
			count=0;
			for(int j=0;j<ar[i].length();j++) {
				if(ar[i].charAt(j)=='a'||ar[i].charAt(j)=='e'||ar[i].charAt(j)=='o'||ar[i].charAt(j)=='i'||ar[i].charAt(j)=='u') {
					count++;
				}
			}
			System.out.println("count in "+ar[i]+" = "+count);
		}
	}

}
