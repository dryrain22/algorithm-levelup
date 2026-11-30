import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Arrays;

class Node {
    int x;
    int y;
    
    public Node(int x, int y) {
    	this.x = x;
        this.y = y;
    }
}

class Solution
{
    static int[][] map;
    static boolean[][] visited;
    static int N;
    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};
    static int answer;
    
	public static void main(String args[]) throws Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T;
		T=Integer.parseInt(br.readLine());

		for(int test_case = 1; test_case <= T; test_case++)
		{
			N = Integer.parseInt(br.readLine());
            map = new int[N][N];
            int maxTaste = Integer.MIN_VALUE;
            answer = 0;
            
            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            	for (int j = 0; j < N; j++) {
                    int taste = Integer.parseInt(st.nextToken());;
                	map[i][j] = taste;
                    maxTaste = Math.max(maxTaste, taste);
                }
            }
            
            for (int day = 0; day < maxTaste; day++) {
                visited = new boolean[N][N];
                answer = Math.max(answer, bfs(day));
            }
            
            System.out.printf("#%d %d\n", test_case, answer);
		}
	}
    
    private static int bfs(int day) {
		Queue<Node> queue = new ArrayDeque<>();
        int cnt = 0;
        
        for (int i = 0; i < N; i++) {
        	for (int j = 0; j < N; j++) {
            	if (map[i][j] > day && !visited[i][j]) {
                    visited[i][j] = true;
                	queue.add(new Node(i,j));
                    
                    while (!queue.isEmpty()) {
                    	Node node = queue.poll();
                        
                        for (int k = 0; k < 4; k++) {
                        	int move_x = node.x + dx[k];
                            int move_y = node.y + dy[k];
                            
                            if (move_x >= 0 && move_x < N && move_y >= 0 && move_y < N && map[move_x][move_y] > day && !visited[move_x][move_y]) {
                            	visited[move_x][move_y] = true;
                                queue.add(new Node(move_x, move_y));
                            }
                        }
                    }
                    cnt++; // 영역 추가
                }
            }
        }
        return cnt;
    }
}