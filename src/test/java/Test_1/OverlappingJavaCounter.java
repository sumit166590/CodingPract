 package Test_1;

public class OverlappingJavaCounter {
    public static void main(String[] args) {
        String input = "javahhbhxjavahscghcjavajava";
        String target = "java";
        int count = 0;

        for (int i = 0; i <= input.length() - target.length(); i++) {
            boolean match = true;
            for (int j = 0; j < target.length(); j++) {
                if (input.charAt(i + j) != target.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                count++;
                // Do not skip characters to allow overlapping
            }
        }

        System.out.println("Number of overlapping 'java' in the string: " + count);
    }
}
