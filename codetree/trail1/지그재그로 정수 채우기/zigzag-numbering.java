import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int arr[][] = new int[N][M];
        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        for (int i = 0; i < M; i++) {
            if(i % 2 == 0) {
            for (int j = 0; j < N; j++) {
                arr[j][i] = cnt;
                cnt++;
                }
            } else {
                for (int j = N-1; j >= 0; j--) {
                    arr[j][i] = cnt;
                    cnt++;
                }
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                sb.append(String.valueOf(arr[i][j]));
                sb.append(" ");
            }
            sb.append("\n");
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}