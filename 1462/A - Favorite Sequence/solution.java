import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] b = new int[n];
            for (int i = 0; i < n; i++) b[i] = sc.nextInt();
 
            int l = 0, r = n - 1;
            while (l <= r) {
                System.out.print(b[l++] + " ");
                if (l <= r) System.out.print(b[r--] + " ");
            }
            System.out.println();
        }
    }
}