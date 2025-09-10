package Test_1;

public class ReverseVowels {
	public static void main(String[] args) {
		String str="hello word";
		char[]arr=str.toCharArray();
//		char[]arr1=new char[arr.length];
		
		int start=0;
		int end=arr.length-1;
		
		while(start<end) {
			while(start<end && isWovel(arr,start)==false) {
				start++;
			}
			while(start<end && isWovel(arr,end)==false) {
				end--;
			}
			char temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
		System.out.println(new String(arr));
	}
	public static boolean isWovel(char[]ch,int num) {
		boolean isVowel=false;
		if(ch[num]=='a'||ch[num]=='e'||ch[num]=='o'||ch[num]=='i'||ch[num]=='u'||
				ch[num]=='A'||ch[num]=='E'||ch[num]=='O'||ch[num]=='I'||ch[num]=='U') {
			isVowel=true;
			return isVowel;
		}
		
		
		return isVowel;
		
	}
	
	

}
