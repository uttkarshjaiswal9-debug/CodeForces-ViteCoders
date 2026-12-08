import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long sum = 0;
            int ops = 0;
            boolean neg = false;
            
            for (int i = 0; i < n; i++) {
                long x = sc.nextLong();
                sum += Math.abs(x);
                if (x < 0 && !neg) {
                    ops++;
                    neg = true;
                } else if (x > 0) {
                    neg = false;
                }
            }
            System.out.println(sum + " " + ops);
        }
    }
}