package Test_1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Animal {
	public static void main(String[] args) {
		Dog dog =new Dog() {
			void eatVeg() {}
		};
		
		dog.eatVeg();
		dog.collectionPractice();

	}
}
abstract class Dog{
	abstract  void eatVeg();



public void collectionPractice() {
	ArrayList<String>list=new ArrayList<>();
	list.add("name");
	list.add("address");
	list.add("age");
	list.add(2,"surname");
	
	Set<String>set=new HashSet<>();
	set.add("null");
	set.add("name1");
	set.add("add");
	set.add("middleName");
	
	Iterator<String>itr=set.iterator();
	while(itr.hasNext()) {
		if(itr.next().equals("name1")) {
			System.out.println("name1 found");
			break;
		}
	}
	
}
}