package Test_1;

public class SumOfNumberInString {

public static void main(String[] args) {
        String input = "abc12xyz34pqr10";
        int sum = findSumOfNumbers(input);
        System.out.println("Sum of numbers in string: " + sum);
    }

    public static int findSumOfNumbers(String str) {
        int sum = 0;
        String temp = "0";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                temp += ch;
            } else {
                sum += Integer.parseInt(temp);
                temp = "0";
            }
        }

        // Add the last number if string ends with a digit
        sum += Integer.parseInt(temp);

        return sum;
    }


}
