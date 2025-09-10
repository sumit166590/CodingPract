package Test_1;

public class HasConsecutiveDuplicates {
	public static void main(String[]args)
	{
		
System.out.println(hasStringContainConsecutiveDuplicate("sumit"));
	}
	public static boolean hasStringContainConsecutiveDuplicate(String str)
	{
		for(int i=0;i<str.length()-1;i++) 
		{
			char currentChar=str.charAt(i);
			char nextChar=str.charAt(i+1);
			if(currentChar==nextChar)
			{
				return true;
			}
		}

		return false;
	}
}
