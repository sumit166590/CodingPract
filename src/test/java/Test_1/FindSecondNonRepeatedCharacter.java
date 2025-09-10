package Test_1;

public class FindSecondNonRepeatedCharacter {
	// Online Java Compiler
	// Use this editor to write, compile and run your Java code online

	
	    public static void main(String[] args) {
	        String s="aabbccdefggr";
	        char[]ch=s.toCharArray();
	        int count =0;
	        boolean isRepeated=false;
	        for(int i=0;i<ch.length-1;i++){
	        	isRepeated=false;
	            for(int j=i+1;j<ch.length;j++){
	                if(ch[i]==ch[j]){
	                    ch[j]=' ';
	                    isRepeated=true;
	                }
	                if(j==ch.length-1&& isRepeated==true) {
	                	ch[i]=' ';
	                }
	            }
	        }
	        for(int i=0;i<ch.length;i++){
	            if(ch[i]!=' '){
	                count++;
	                if(count ==2){
	                    System.out.println(ch[i]);
	                }
	            }
	        }
	        
	    }
	}
