package Test_1;

public class IsStringImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word="hello";
		String modifiedWord=word.concat("world");
		if(word==modifiedWord) {


            System.out.println("String is mutable.");
        } else {
            System.out.println("String is immutable.");
        }


	}

}
