import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
            String s = sc.next();
            s += s;
            int lastG = -1, ans = 0;
            for (int i = 2 * n - 1; i >= 0; i--) {
                if (s.charAt(i) == 'g') lastG = i;
                if (i < n && s.charAt(i) == c && lastG != -1) {
                    ans = Math.max(ans, lastG - i);
                }
            }
            System.out.println(ans);
        }
    }
}