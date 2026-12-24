import java.io.*;
import java.util.*;

public class Main {
    static int num = 1;
    static int[][] arr;
    static int N;
    static int M;
    public static void fill(int row, int col) {
        while(col >= 0 && row < N) {
            arr[row][col] = num;
            num++;
            row++;
            col--;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        StringBuilder sb = new StringBuilder();
        arr = new int[N][M];

        for (int i = 0; i < M; i++) {
            fill(0, i);
        }

        for (int i = 1; i < N; i++) {
            fill(i, M-1);
        }
        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                sb.append(String.valueOf(arr[i][j]));
                sb.append(String.valueOf(" "));
            }
            sb.append(String.valueOf("\n"));
        }

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}