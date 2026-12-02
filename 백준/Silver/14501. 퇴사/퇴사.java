import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main
{       
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));      		
        StringTokenizer st;
        int N = Integer.parseInt(br.readLine());
        int[][] arr = new int[N+1][2];
        int[] dp = new int[N+2];
            
        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }

        for (int i = 1; i <= N; i++) {
            int day = arr[i][0];
            int pay = arr[i][1];
            // 상담을 하지않을 때를 생각하고 계산
            dp[i+1] = Math.max(dp[i+1], dp[i]);
            
            int nextDay = i + day;
            if (nextDay <= N+1) {
                dp[nextDay] = Math.max(dp[nextDay], dp[i] + pay);
            }
        }
        System.out.println(dp[N+1]);
    }   
}