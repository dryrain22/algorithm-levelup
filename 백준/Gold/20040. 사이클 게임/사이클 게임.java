import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.ArrayDeque;

class Main {
    static int[] parent;
    static int[] size;

    static int find(int x) {
        // 루트면 반환
        if (parent[x] == x) return x;

        // 루트를 찾으러 가면서 재귀가 끝날 때, 부모노드도 루트노드로 갱신
        return parent[x] = find(parent[x]);
    }

    static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (size[a] < size[b]) {
            size[b] += size[a];
            parent[rootA] = rootB;
        } else {
            size[a] += size[b];
            parent[rootB] = rootA;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        parent = new int[N+1];
        size = new int[N+1];

        // 초기화
        for (int i = 1; i <= N; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        
        for (int i = 1; i <= M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            if (find(a) == find(b)) {
                System.out.println(i);
                System.exit(0);
            }
            union(a,b);
        }
        System.out.println(0);
    }
}