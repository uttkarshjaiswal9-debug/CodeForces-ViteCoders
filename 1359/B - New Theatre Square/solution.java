import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt(), m = sc.nextInt(), x = sc.nextInt(), y = Math.min(2 * x, sc.nextInt());
            long ans = 0;
            while (n-- > 0) {
                char[] s = sc.next().toCharArray();
                for (int j = 0; j < m; j++) {
                    if (s[j] == '.') {
                        if (j + 1 < m && s[j + 1] == '.') {
                            ans += y;
                            j++;
                        } else {
                            ans += x;
                        }
                    }
                }
            }
            System.out.println(ans);
        }
    }
}