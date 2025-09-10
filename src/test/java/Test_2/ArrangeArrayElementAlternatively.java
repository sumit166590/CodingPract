package Test_2;

public class ArrangeArrayElementAlternatively {
	public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int[] arr = {0,0,0,0,5,5,5,5,5};
        int temp = 0;
        int firstCounter=0,secondCounter=0;
        int[] arr2 = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            if(arr[i]==arr[0]){
                firstCounter++;
            }
            else{
                secondCounter++;
            }
            if(arr[0]!=arr[i]){
               temp =  arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if(i%2==0 && firstCounter>0){
                arr2[i]=arr[0];
                firstCounter--;
            }else{
                if(secondCounter>0){
                    arr2[i]=temp;
                    secondCounter--;
                }
            }
        }
        for(int j : arr2){
            System.out.print(j);
        }
    }

}
