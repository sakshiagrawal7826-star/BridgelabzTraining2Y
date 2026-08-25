import java.util.*;

class UniqueCharacters {
    static char[] unique(String s) {
        char[] a = new char[s.length()];
        int k = 0;

        for (int i = 0; i < s.length(); i++) {
            boolean found = false;

            for (int j = 0; j < i; j++)
                if (s.charAt(i) == s.charAt(j))
                    found = true;

            if (!found)
                a[k++] = s.charAt(i);
        }

        return Arrays.copyOf(a, k);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        System.out.println(Arrays.toString(unique(s)));
    }
}