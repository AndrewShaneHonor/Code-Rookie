import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        String temp = s + s;
        int max = 0;

        for (int i = 0; i < n; i++) {
            HashSet<Character> set = new HashSet<>();
            int sum = 0;

            for (int j = i; j < i + n; j++) {
                char ch = temp.charAt(j);
                if (set.contains(ch)) {
                    break;
                }
                set.add(ch);
                sum = sum + (ch - 'a' + 1);
                if (sum > max) {
                    max = sum;
                }
            }
        }
        System.out.println(max);
    }
}