import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeSet;
import java.util.Collections;

class Solution {
    static int N;
    static char[] arr;
    static TreeSet<Integer> treeSet = new TreeSet<>(Collections.reverseOrder());
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        
        for(int test_case = 1; test_case <= T; test_case++)
		{
            StringTokenizer st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            arr = new char[N];
            String num = br.readLine();
            
            for (int i = 0; i < num.length(); i++) {
                arr[i] = num.charAt(i);   
            }

            // 4번 동안 배열 한칸씩 밀기
            for (int cnt = 0; cnt < N/4; cnt++) {
                rotate();
            }

            int idx = 0;
            int answer = 0;
            for (int t : treeSet) {
                if (idx == K-1) {
                    answer = t;
                    break;
                }
                idx++;
            }
            
            System.out.printf("#%d %d\n", test_case, answer);
            treeSet.clear();
		}
    }

    private static void rotate() {
        char last = arr[arr.length-1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = last;
        addTree();
    }

    private static void addTree() {
        for (int i = 0; i < 4; i++) {
            char[] chArr = new char[N/4];
            int idx = 0;
            for (int j = (N/4)*i; j < (N/4)*(i+1); j++) {
                chArr[idx] = arr[j];
                idx++;
            }

            // 16진수 -> 10진수 변환
            treeSet.add(Integer.parseInt(new String(chArr), 16));
        }
    }
}