import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Queue;
import java.util.ArrayDeque;

public class Main {
    static int N, M;
    static int[][] map;
    static int[][] copyMap;
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int answer;
    
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        
        
        // 벽 세우기
        answer = 0;
        backTracking(0);
        
        System.out.println(answer);
	}
    
    private static void backTracking(int depth) {
        if (depth == 3) {
            bfs();
            answer = Math.max(answer, getSafeArea());
            return;
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 0) {
                    map[i][j] = 1; // 벽을세움
                    backTracking(depth + 1);
                    map[i][j] = 0; // 벽을 되돌려놓음
                }
            }
        }
    }
    
    private static void bfs() {
        copyMap = new int[N][];
        for (int i = 0; i < N; i++) {
            copyMap[i] = map[i].clone();
        }
        
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (map[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
            }
        }
        
        while (!queue.isEmpty()) {
            int[] node = queue.poll();
            
            for (int i = 0; i < 4; i++) {
                int move_x = node[0] + dx[i];
                int move_y = node[1] + dy[i];
                
                if (0 <= move_x && move_x < N && 0 <= move_y && move_y < M 
                   && copyMap[move_x][move_y] == 0) {
                    copyMap[move_x][move_y] = 2;
                    queue.add(new int[]{move_x, move_y});
                }
            }
        }
    }
    
    private static int getSafeArea() {
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (copyMap[i][j] == 0) cnt++;
            }
        }
        return cnt;
    }
}