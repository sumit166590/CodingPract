package Test_1;

public class FindDuplicateCharacter {
	public static void main(String[] args) {
		String s="sumit rajendra shindes";
		char[]c=s.toCharArray();
		for(int i=0;i<s.length()-1;i++) {
			int count =1;
			for(int j=i+1;j<s.length();j++) {
				if(c[i]==c[j]) {
					count++;
					c[j]=' ';
				}
			}
			if(count >1 && c[i]!=' ') {
				System.out.println("character "+c[i]+" is repeated "+count+" times");
			}

		}
	}

}
