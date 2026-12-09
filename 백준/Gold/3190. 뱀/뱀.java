import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;
import java.util.Queue;
import java.util.ArrayDeque;

class Main {
    static int N;
    static int[][] board;
    static boolean[][] visited;
    static String[] direction;
    // 0: 동쪽, 1: 남쪽, 2: 서쪽, 3: 북쪽
    static int[] dx = {0,1,0,-1};
    static int[] dy = {1,0,-1,0};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        int K = Integer.parseInt(br.readLine());
        board = new int[N][N];
        visited = new boolean[N][N];
        direction = new String[10001];
        Arrays.fill(direction, "");
        
        for (int i = 0; i < K; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            board[x-1][y-1] = 1; // 사과 위치 기록
        }

        int L = Integer.parseInt(br.readLine());
        for (int i = 0; i < L; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            int time = Integer.parseInt(st.nextToken());
            direction[time] = st.nextToken();
        }

        int answer = start();
        System.out.println(answer);
    }

    private static int start() {
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{0,0});
        visited[0][0] = true;

        int t = 0;
        int d = 0;
        int start_x = 0;
        int start_y = 0;
        while (true) {
            t++; // 시간 증가    
            int move_x = start_x + dx[d];
            int move_y = start_y + dy[d];
    
            // 벽 충돌
            if (move_x < 0 || N <= move_x || move_y < 0 || N <= move_y) return t; 
    
            // 자기 몸통 충돌
            if (visited[move_x][move_y]) return t;
    
            // 머리 좌표 추가
            queue.add(new int[]{move_x, move_y});
            visited[move_x][move_y] = true;
    
            if (board[move_x][move_y] == 1) {
                board[move_x][move_y] = 0; // 사과 제거
            } else {
                // 사과 없으면 꼬리 제거
                int[] tail = queue.poll();
                visited[tail[0]][tail[1]] = false;
            }
            // 시작좌표 갱신(머리좌표로)
            start_x = move_x;
            start_y = move_y;

            // 방향 전환
            if (!direction[t].equals("")) {
                d = getDirection(d, direction[t]);
            }
        }
    }
    
    // 현재 위치 기준으로 입력받은 방향 문자열로 방향 계산
    private static int getDirection(int direct, String d) {
        if (d.equals("D")) {
            direct = (direct + 1) % 4;    
        } else if (d.equals("L")) {
            direct = (direct + 3) % 4;
        }

        return direct;
    }
}