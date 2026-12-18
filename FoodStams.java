
import java.util.*;

public class FoodStams {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        long[] v = new long[n];
        long[] d = new long[n];

        for (int i = 0; i < n; i++) {
            v[i] = sc.nextLong();
        }

        for (int i = 0; i < n; i++) {
            d[i] = sc.nextLong();
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(b[0], a[0])
        );

        for (int i = 0; i < n; i++) {
            pq.add(new long[]{v[i], d[i]});
        }

        long ans = 0;

        for (int i = 0; i < m; i++) {

            long[] curr = pq.poll();

            if (curr[0] <= 0) {
                break;
            }

            ans += curr[0];

            curr[0] -= curr[1];

            if (curr[0] > 0) {
                pq.add(curr);
            }
        }

        System.out.println(ans);
        sc.close();
    }
}
