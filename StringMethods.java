package labPractice;

public class StringMethods {
	public static void main(String[] args) {
        // Initialize some sample strings
        String str1 = "Hello";
        String str2 = "World";
        String str3 = "hello";

        // 1. Concatenation
        String concatenated = str1 + " " + str2;
        System.out.println("Concatenation: " + concatenated);

        // 2. Length
        System.out.println("Length of str1: " + str1.length());
        System.out.println("Length of concatenated string: " + concatenated.length());

        // 3. Character at a specific index
        System.out.println("Character at index 1 in str1: " + str1.charAt(1));

        // 4. Substring
        String substring = concatenated.substring(0, 5);
        System.out.println("Substring of concatenated string (0,5): " + substring);

        // 5. Index of a character or substring
        int index = str2.indexOf('o');
        System.out.println("Index of 'o' in str2: " + index);

        // 6. Compare two strings
        boolean isEqual = str1.equals(str3);
        System.out.println("str1 equals str3: " + isEqual);

        // 7. Case insensitive comparison
        boolean isEqualIgnoreCase = str1.equalsIgnoreCase(str3);
        System.out.println("str1 equalsIgnoreCase str3: " + isEqualIgnoreCase);

        // 8. Convert to Upper Case
        String upperCase = str1.toUpperCase();
        System.out.println("str1 in uppercase: " + upperCase);

        // 9. Convert to Lower Case
        String lowerCase = str2.toLowerCase();
        System.out.println("str2 in lowercase: " + lowerCase);

        // 10. Replace characters
        String replacedStr = concatenated.replace('o', '0');
        System.out.println("Replaced 'o' with '0': " + replacedStr);

        // 11. Trim leading and trailing spaces
        String strWithSpaces = "   Hello World   ";
        String trimmedStr = strWithSpaces.trim();
        System.out.println("Trimmed string: '" + trimmedStr + "'");

        // 12. Split a string
        String sentence = "Java is awesome!";
        String[] words = sentence.split(" ");
        System.out.println("Words in sentence:");
        for (String word : words) {
            System.out.println(word);
        }

        // 13. Check if string contains another string
        boolean contains = sentence.contains("awesome");
        System.out.println("Does the sentence contain 'awesome'? " + contains);

        // 14. Starts with / Ends with
        boolean startsWith = str1.startsWith("He");
        System.out.println("str1 starts with 'He': " + startsWith);

        boolean endsWith = str2.endsWith("ld");
        System.out.println("str2 ends with 'ld': " + endsWith);

        // 15. String to Char Array
        char[] charArray = str1.toCharArray();
        System.out.println("str1 as char array: ");
        for (char c : charArray) {
            System.out.print(c + " ");
        }
        System.out.println();

        // 16. String formatting
        String formattedString = String.format("The value of str1 is: %s", str1);
        System.out.println("Formatted string: " + formattedString);
    }
}