import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    static int N;
    static int[][] map;
    static int[][] minCost;
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    
    static class Node implements Comparable<Node> {
        int x;
        int y;
        int cnt;

        public Node(int x, int y, int cnt) {
            this.x = x;
            this.y = y;
            this.cnt = cnt;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.cnt, other.cnt);
        }
    }

    public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
		int T;
		T = Integer.parseInt(br.readLine());

		for(int test_case = 1; test_case <= T; test_case++)
		{
            N = Integer.parseInt(br.readLine());
            map = new int[N][N];
            minCost = new int[N][N];
            
            for (int i = 0; i < N; i++) {
                String num = br.readLine();
                Arrays.fill(minCost[i], Integer.MAX_VALUE);
                
                for (int j = 0; j < num.length(); j++) {
                    map[i][j] = num.charAt(j) - '0';
                }
            }

            System.out.printf("#%d %d\n", test_case, bfs());
		}
	}

    private static int bfs() {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(0,0,0));
        minCost[0][0] = 0;
        
        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int now_x = node.x;
            int now_y = node.y;
            int now_cnt = node.cnt;

            // 현재 칸이 최소비용보다 크다면 스킵
            if (now_cnt > minCost[now_x][now_y]) {
                continue;
            }

            for (int i = 0; i < 4; i++) {
                int move_x = now_x + dx[i];
                int move_y = now_y + dy[i];

                if (0 <= move_x && move_x < N && 0 <= move_y && move_y < N) {
                    int next_cnt = now_cnt + map[move_x][move_y];
                    if (next_cnt < minCost[move_x][move_y]) {
                        minCost[move_x][move_y] = next_cnt;
                        pq.add(new Node(move_x, move_y, next_cnt));
                    }
                }
            }
        }
        return minCost[N-1][N-1];
    }
}