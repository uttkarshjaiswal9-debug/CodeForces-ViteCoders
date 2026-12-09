import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt(), m = sc.nextInt(), k = sc.nextInt();
            char[] a = sc.next().toCharArray(), b = sc.next().toCharArray();
            Arrays.sort(a);
            Arrays.sort(b);
 
            StringBuilder c = new StringBuilder();
            int i = 0, j = 0, ca = 0, cb = 0;
            while (i < n && j < m) {
                if ((a[i] < b[j] && ca < k) || cb == k) {
                    c.append(a[i++]);
                    ca++; cb = 0;
                } else {
                    c.append(b[j++]);
                    cb++; ca = 0;
                }
            }
            System.out.println(c);
        }
    }
}