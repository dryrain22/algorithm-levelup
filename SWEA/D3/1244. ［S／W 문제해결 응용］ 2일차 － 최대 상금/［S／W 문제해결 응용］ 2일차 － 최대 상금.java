import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.Arrays;

class Solution
{
    static int[] arr;
    static boolean[][] visited;
    static int changeCnt;
    static int answer;
    
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T;
		T=Integer.parseInt(br.readLine());

		for(int test_case = 1; test_case <= T; test_case++)
		{
			StringTokenizer st = new StringTokenizer(br.readLine());
            String num = st.nextToken();
            changeCnt = Integer.parseInt(st.nextToken());
            
            int length = num.length();
            arr = new int[length];
            
            for (int i = 0; i < length; i++) {
            	arr[i] = num.charAt(i) - '0';
            }
            
            answer = 0;
            visited = new boolean[changeCnt+1][1000000];
            dfs(0);

            System.out.printf("#%d %d\n", test_case, answer);
		}
	}
    
    private static void dfs(int depth) {
        int currentNum = 0;
        // 현재 숫자 계산
        for (int n : arr) {
        	currentNum = currentNum * 10 + n;
        }
        
        // 현재 depth에서 이미 만든 숫자면 가지치기
        if (visited[depth][currentNum]) return;
        visited[depth][currentNum] = true; // 방문처리
        
        // 합 계산
    	if (depth == changeCnt) {
            answer = Math.max(answer, currentNum);
			return;
        }
                        
		for (int i = 0; i < arr.length; i++) {
        	for (int j = i+1; j < arr.length; j++) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                dfs(depth+1);

                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }       
    }
}