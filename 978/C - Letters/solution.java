import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
        long[] a = new long[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) a[i] = Long.parseLong(st.nextToken());
        st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int i = 0;
        long sum = 0;
        while (m-- > 0) {
            long b = Long.parseLong(st.nextToken());
            while (b > sum + a[i]) sum += a[i++];
            sb.append(i + 1).append(' ').append(b - sum).append('
');
        }
        System.out.print(sb);
    }
}