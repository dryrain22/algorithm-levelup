import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;

class Main
{       
    static int[] parent;
    static int[] size;
    
    // 루트 노드 찾기
    static int find(int x) {
        if (parent[x] == x) return x;
        
        return parent[x] = find(parent[x]); 
    }

    static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        
        if (rootA == rootB) {
            return; 
        }

        if (size[rootA] < size[rootB]) {
            size[rootB] += size[rootA];
            parent[rootA] = rootB;
        } else {
            size[rootA] += size[rootB];
            parent[rootB] = rootA;
        }
    }
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));      		
        StringTokenizer st;
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());
        parent = new int[N+1];
        size = new int[N+1];
        int[][] city = new int[N+1][N+1];
        int[] plan = new int[M+1];
        
        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 1; j <= N; j++) {
                city[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= M; i++) {
            plan[i] = Integer.parseInt(st.nextToken());
        }

        // 초기화
        for (int i = 1; i <= N; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N; j++) {
                if (city[i][j] == 1) {
                     union(i,j);       
                }
            }
        }

        int first = plan[1];
        int root = parent[first];
        boolean isConnected = true;
        for (int i = 2; i <= M; i++) {
            if (parent[plan[i]] != root) {
                isConnected = false;
            }
        }
        System.out.println(isConnected ? "YES" : "NO");
    }   
}