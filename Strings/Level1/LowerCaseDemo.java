import java.util.Scanner;
public class LowerCaseDemo {
    static String convertToLower(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);
            }
            result = result + ch;
        }
        return result;
    }
    static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length())
            return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i))
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String userResult = convertToLower(text);
        String builtInResult = text.toLowerCase();
        System.out.println("Using charAt(): " + userResult);
        System.out.println("Using toLowerCase(): " + builtInResult);
        System.out.println("Both are same: " +
                compareStrings(userResult, builtInResult));
    }
}