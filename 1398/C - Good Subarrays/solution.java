import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
 
            Map<Integer, Long> map = new HashMap<>();
            map.put(0, 1L);
 
            int sum = 0;
            long ans = 0;
 
            for (int i = 0; i < n; i++) {
                sum += s.charAt(i) - '0';
                int x = sum - i - 1;
 
                ans += map.getOrDefault(x, 0L);
                map.put(x, map.getOrDefault(x, 0L) + 1);
            }
 
            System.out.println(ans);
        }
    }
}