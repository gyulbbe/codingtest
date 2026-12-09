import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int arr[] = new int[n];
        for (int i = n-1; i >= 0; i--) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 1. 왼쪽부터 오른쪽 까지 모든 경우의 수 구한 다음 최대 이익을 구한다.(2중 for문)
        int max = 0;
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j < n; j++) {
                // System.out.println("arr[i] = " + arr[i] + ", arr[j] = " + arr[j]);
                // System.out.println("max = " + max);
                max = Math.max(max, arr[i]-arr[j]);
            }
        }
        sb.append(String.valueOf(max));
        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}