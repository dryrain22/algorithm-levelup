import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Queue;
import java.util.ArrayDeque;

class Solution
{
    static int N;
    static char[][] map;
    static boolean[][] visited;
    static int[] dx = {-1,1,0,0,-1,-1,1,1};
    static int[] dy = {0,0,-1,1,-1,1,-1,1};
    static int answer;
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T;
		T = Integer.parseInt(br.readLine());
		
		for(int test_case = 1; test_case <= T; test_case++)
		{
			N = Integer.parseInt(br.readLine());
            map = new char[N][N];
            visited = new boolean[N][N];
            
            for (int i = 0; i < N; i++) {
                String str = br.readLine();
            	for (int j = 0; j < N; j++) {
                	map[i][j] = str.charAt(j);
                }
            }
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (map[i][j] == '.') {
						map[i][j] = (char) ('0' + countMine(i,j));
                    }
                 }
         	}
            
            answer = 0;
            // 0인 곳 BFS로 한번에 클릭 처리
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (map[i][j] == '0'  && !visited[i][j]) {
                        bfs(i, j);
                    }
                }
            }
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (map[i][j] != '*' && !visited[i][j]) {
                        answer++;
                    }
                }
            }
            
            System.out.printf("#%d %d\n", test_case, answer); 
        }
	}
    
    static private int countMine(int x, int y) {
        int cnt = 0;
    	for (int i = 0; i < 8; i++) {
        	int move_x = x + dx[i];
            int move_y = y + dy[i];
            
            if (0 <= move_x && move_x < N && 0 <= move_y && move_y < N && map[move_x][move_y] == '*') cnt ++;
        }
        return cnt;
    }
    
    static private void bfs(int x, int y) {
        visited[x][y] = true;
		Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{x,y});
		
        while (!queue.isEmpty()) {
        	int[] cur = queue.poll();
            
            for (int i = 0; i < 8; i++) {
            	int move_x = cur[0] + dx[i];
                int move_y = cur[1] + dy[i];
                
                if (0 <= move_x && move_x < N && 0 <= move_y && move_y < N && map[move_x][move_y] != '*' && !visited[move_x][move_y]) {
                    visited[move_x][move_y] = true;
                    if (map[move_x][move_y] == '0') {
                    	queue.add(new int[]{move_x, move_y});
                    }
                }
            }
        }
        answer++;
    }
}