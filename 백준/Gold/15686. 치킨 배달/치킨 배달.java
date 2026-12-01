import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;

class Main
{   
    static int N, M;
    static int[][] map;
    static boolean[][] visited;
    static int answer = Integer.MAX_VALUE;
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][N];
        visited = new boolean[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());    
            }
        }
            
        dfs(0, 0, 0);
        System.out.println(answer);		
	}
    
    private static void dfs(int start_x, int start_y, int depth) {
        // 최대 폐업갯수 도달시 모든 집까지의 치킨거리 합
        if (depth == M) {
            // 치킨집에서 모든 집까지 치킨거리 합
            answer = Math.min(answer, getChickenDistance());
            return;
        }

        // 탐색할 때, 이전 좌표 이후부터 탐색할 수 있도록
        for (int i = start_x; i < N; i++) {
            start_y = (i == start_x ? start_y : 0);
            for (int j = start_y; j < N; j++) {
                if (map[i][j] != 2) continue;
                visited[i][j] = true;
                
                int next_x = i;
                int next_y = j + 1;

                if (next_y == N) {
                    next_y = 0;
                    next_x++;
                }

                dfs(next_x, next_y, depth+1);
                visited[i][j] = false;
            }
        }
    }

    private static int getChickenDistance() {
        int chickenDistance = 0;
        for (int i = 0; i < N; i++) {                
            for (int j = 0; j < N; j++) {
                if (map[i][j] != 1) continue;
                int min = Integer.MAX_VALUE;
                for (int x = 0; x < N; x++) {
                    for (int y = 0; y < N; y++) {
                        if (!visited[x][y]) continue;
                        
                        int distance = Math.abs(x-i) + Math.abs(y-j);
                        min = Math.min(min, distance); 
                    }
                }
                chickenDistance += min;
            }
        }
        return chickenDistance;
    }
}