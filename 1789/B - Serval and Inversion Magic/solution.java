import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int diff = 0;
            for (int i = 0; i < n / 2; i++) {
                if (s.charAt(i) != s.charAt(n - 1 - i) && (i == 0 || s.charAt(i - 1) == s.charAt(n - i))) {
                    diff++;
                }
            }
            System.out.println(diff <= 1 ? "Yes" : "No");
        }
    }
}