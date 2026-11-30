import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] a = new long[n], b = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
            b[i] = a[i];
        }
        Arrays.sort(b);
        for (int i = 1; i < n; i++) {
            a[i] += a[i - 1];
            b[i] += b[i - 1];
        }
        int m = sc.nextInt();
        while (m-- > 0) {
            int t = sc.nextInt(), l = sc.nextInt(), r = sc.nextInt();
            System.out.println(t == 1 ? a[r - 1] - (l > 1 ? a[l - 2] : 0) : b[r - 1] - (l > 1 ? b[l - 2] : 0));
        }
    }
}