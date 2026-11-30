import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
    static int N;
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int[][] map;
    static int[] dp;
    
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T;
		T=sc.nextInt();
		
		for(int test_case = 1; test_case <= T; test_case++)
		{
            N = sc.nextInt();
            map = new int[N][N];
            dp = new int[N*N+1];
            
			for (int i = 0; i < N; i++) {
            	for (int j = 0; j < N; j++) {
                    map[i][j] = sc.nextInt();
            	}
			}
            
            int minRoom = 0, maxCnt = 0;
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    int cnt = dfs(i, j);
                    
                    if (cnt > maxCnt || (cnt == maxCnt && map[i][j] < minRoom)) {
                        maxCnt = cnt;
                        minRoom = map[i][j];
                    }
                }
            }
            
            System.out.printf("#%d %d %d\n", test_case, minRoom, maxCnt);
        }
	}
    
    private static int dfs(int x, int y) {
        int num = map[x][y];
   	 	if (dp[num] != 0) return dp[num];
        
        int ans = 1;
        for (int i = 0; i < 4; i++) {
        	int move_x = x + dx[i];
            int move_y = y + dy[i];
            
           if (move_x < 0 || move_y < 0 || move_x >= N || move_y >= N) continue;
            if (map[move_x][move_y] == map[x][y] + 1) {
                ans = dfs(move_x, move_y) + 1;
                break;
            }
        }
        dp[num] = ans;
        return ans;
        
    }
}