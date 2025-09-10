package Test_1;

import java.util.HashMap;

public class FindWovelsAndAddInMapWithOccurance {
	public static void main(String[] args) {
		String name="sumit rajendra ramchandra shinde";
		HashMap<Character,Integer>map=new HashMap<>();
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)=='a'||name.charAt(i)=='e'||name.charAt(i)=='o'||name.charAt(i)=='i'||name.charAt(i)=='u') {
				if(!map.containsKey(name.charAt(i))) {
					map.put(name.charAt(i), 1);
				}else {
					int count=map.get(name.charAt(i));
					map.put(name.charAt(i), count+1);
					
				}
			}
		}
		System.out.println(map);
	}

}
