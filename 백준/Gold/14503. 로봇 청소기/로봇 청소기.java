import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    private static int N, M;
    private static int[][] map;
    private static int[] dx = {-1,0,1,0};
    private static int[] dy = {0,1,0,-1};
    private static int answer = 0;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        map = new int[N][M];
        
        st = new StringTokenizer(br.readLine());
        int start_x = Integer.parseInt(st.nextToken());
        int start_y = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        clean(start_x, start_y, d);
        System.out.println(answer);
    }

    private static void clean(int r, int c, int d) {
        // 청소되지 않았다면 cnt + 1
        if (map[r][c] == 0) {
            map[r][c] = 2; // 청소처리
            answer++;
        }

        for (int i = 0; i < 4; i++) {
            d = (d + 3) % 4; // 반시계 90도 회전
            int move_x = r + dx[d];
            int move_y = c + dy[d];

            if (0 <= move_x && move_x < N && 0 <= move_y && move_y < M) {
                // 청소되지 않은 곳이 있는 경우
                if (map[move_x][move_y] == 0) {                    
                    clean(move_x, move_y, d);
                    return;
                }
            }
        }

        // 주변 모두 청소X -> 후진
        int move_x = r - dx[d];
        int move_y = c - dy[d];
            
        if (0 <= move_x && move_x < N && 0 <= move_y && move_y < M) {
            if (map[move_x][move_y] == 1) { // 벽이라면
                return;
            }

            // 벽이 아니면, 후진한 곳에서 다시 반복
            clean(move_x, move_y, d);
        }
    }   
}