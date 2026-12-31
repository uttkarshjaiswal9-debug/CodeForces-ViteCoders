import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()), k = Integer.parseInt(st.nextToken()), q = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            long ans = 0, len = 0;
            for (int i = 0; i < n; i++) {
                if (Integer.parseInt(st.nextToken()) <= q) {
                    if (++len >= k) ans += len - k + 1;
                } else len = 0;
            }
            sb.append(ans).append('
');
        }
        System.out.print(sb);
    }
}