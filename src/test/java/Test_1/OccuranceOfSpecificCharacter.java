package Test_1;

public class OccuranceOfSpecificCharacter {
	public static void main(String[] args) {
		String s="java";
		int flength=s.length();
		s=s.replaceAll("a", "");
		int slength=s.length();
		int count=-slength+flength;
		System.out.println(count);
	}

}
