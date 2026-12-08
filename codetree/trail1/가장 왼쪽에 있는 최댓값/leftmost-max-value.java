import java.io.*;
import java.util.*;

public class Main {
    static List<Integer> list;
    static int n;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();
        list = new ArrayList<>();
        int arr[] = new int[1001];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            list.add(num);
            arr[num-1]++;
        }
        
        int max = 0; // 최댓값
        int maxIndex = -1; // 최댓값 위치
        int maxCnt = 0; // 최댓값 갯수
        int N = n;

        while(maxIndex != 0) {
            // 1. 최댓값 구한다.
            max = getMax(N);

            
            maxIndex = getMaxIndex(max);
            N = maxIndex;
            sb.append(N+1 + " ");
        }

        // System.out.println("max : " + max);
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }

    // 파라미터 : 0부터 어디까지
    // 반환 : 최댓값
    private static int getMax(int end) {
        int max = 0; // 최댓값
        for (int i = 0; i < end; i++) {
            max = Math.max(max, list.get(i));
        }
        return max;
    }

    // 파라미터 : 최댓값
    // 반환 : 최댓값 중 가장 왼쪽 위치
    private static int getMaxIndex(int max) {
        int maxIndex = -1;

        for (int i = 0; i < n; i++) {
            if(list.get(i) == max) {
                maxIndex = i;
                break;
            }
        }

        return maxIndex;
    }
}