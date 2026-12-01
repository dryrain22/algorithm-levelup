import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.List;
import java.util.ArrayList;

class Solution
{       
    static int[] parent; // 부모 노드 배열
    static int[] size; // 집합 사이즈 배열
    
    static int find(int node) {
    	if (parent[node] == node) return node; // 루트노드일시 return
        
        return parent[node] = find(parent[node]); // 부모 노드 탐색 및 경로 압축(탐색한 부모노드의 값을 루트 노드의 값으로)
    }
    
    static void union(int num1, int num2) {
    	int root1 = find(num1);
        int root2 = find(num2);
        
        if (root1 == root2) return; // 루트노드가 같으면 return
        // Union By Size 적용(사이즈가 큰 집합에 합류)
        if (size[num1] < size[num2]) {
       		size[num2] += size[num1];
            parent[root1] = root2; // num1의 루트 노드를 num2의 루트 노드로 변경(합류)
        } else {
        	size[num1] += size[num2];
            parent[root2] = root1;
        }
    }
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T;
		T=Integer.parseInt(br.readLine());
        
		for(int test_case = 1; test_case <= T; test_case++)
		{
            StringBuilder sb = new StringBuilder();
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
            
            for (int i = 0; i < M; i++) {
                st = new StringTokenizer(br.readLine());
                
                int action = Integer.parseInt(st.nextToken());
                int num1 = Integer.parseInt(st.nextToken());
                int num2 = Integer.parseInt(st.nextToken());

                if (action == 0) {
                    union(num1, num2);
                } else {
                	sb.append(find(num1) == find(num2) ? '1' : '0');
                }
            }         

            System.out.printf("#%d %s\n", test_case, sb);
		}
	}
    
}