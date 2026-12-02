import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;

class Main
{       
    static int[] parent;
    static int[] size;
    static int[] fee;
    
    // 루트 노드 찾기
    static int find(int x) {
        if (parent[x] == x) return x;
        
        return parent[x] = find(parent[x]); 
    }

    static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        
        // 이미 친구
        if (rootA == rootB) {
            return; 
        }

        int min = Math.min(fee[rootA], fee[rootB]);
        
        if (size[rootA] < size[rootB]) {
            size[rootB] += size[rootA];
            parent[rootA] = rootB;
            fee[rootB] = min;
        } else {
            size[rootA] += size[rootB];
            parent[rootB] = rootA;
            fee[rootA] = min;
        }
    }
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));      		
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        fee = new int[N+1]; // 친구비 배열
        parent = new int[N+1];
        size = new int[N+1];

        // 초기화
        for (int i = 1; i <= N; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            fee[i] = Integer.parseInt(st.nextToken());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            union(a,b);
        }

        int answer = 0;
        for (int i = 1; i <= N; i++) {            
            if (parent[i] == i) {
                answer += fee[i];
            }
        }

        if (answer <= K) System.out.print(answer);
        else System.out.print("Oh no");
    }   
}