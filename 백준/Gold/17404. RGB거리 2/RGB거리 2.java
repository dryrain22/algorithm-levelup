import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static int N;
    private static int[][] cost;
    private static int[][] dp;
    private static final int INF = 10_000_000;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        N = Integer.parseInt(br.readLine());
        cost = new int[N][3];
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < 3; j++) {
                cost[i][j] = Integer.parseInt(st.nextToken());    
            }
        }

        int answer = Integer.MAX_VALUE;
        // 첫번째 페인트 고정(순서대로)
        for (int i = 0; i < 3; i++) {
            paint(i);

            for (int j = 0; j < 3; j++) {
                if (i == j) continue;
                answer = Math.min(answer, dp[N-1][j]);
            }
        }
        
        System.out.println(answer);
    }

    private static void paint(int color) {
        dp = new int[N][3];

        for (int i = 0; i < 3; i++) {
            dp[0][i] = (i == color) ? cost[0][i] : INF;    
        }

        for (int i = 1; i < N; i++) {
            dp[i][0] = Math.min(dp[i-1][1], dp[i-1][2]) + cost[i][0];
            dp[i][1] = Math.min(dp[i-1][0], dp[i-1][2]) + cost[i][1];
            dp[i][2] = Math.min(dp[i-1][0], dp[i-1][1]) + cost[i][2];
        }
    }
}