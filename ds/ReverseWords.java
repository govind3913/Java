package ds;

public class ReverseWords {

    public static String reverseWords(String str) {

        StringBuilder result = new StringBuilder();
        int i = str.length() - 1;

        while (i >= 0) {

            // Skip spaces
            while (i >= 0 && str.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            int end = i;

            // Find the beginning of the word
            while (i >= 0 && str.charAt(i) != ' ') {
                i--;
            }

            // Append the word
            if (!result.isEmpty()) {
                result.append(" ");
            }

            result.append(str, i + 1, end + 1);
        }

        return result.toString();
    }

    static void main(String[] args) {

        String input =
                "Java is a powerful programming language";

        System.out.println(reverseWords(input));
    }
}


