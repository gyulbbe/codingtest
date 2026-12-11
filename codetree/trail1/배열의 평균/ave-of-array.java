import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st1 = new StringTokenizer(br.readLine());
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int arr[][] = new int[2][4];
        for (int i = 0; i < 4; i++) {
            arr[0][i] = Integer.parseInt(st1.nextToken());
        }

        for (int i = 0; i < 4; i++) {
            arr[1][i] = Integer.parseInt(st2.nextToken());
        }



        // 가로 평균
        for (int i = 0; i < 2; i++) {
            BigDecimal sum = new BigDecimal("0");
            for (int j = 0; j < 4; j++) {
                BigDecimal a = new BigDecimal(String.valueOf(arr[i][j]));
                sum = sum.add(a);

            }
            BigDecimal avg = sum.divide(BigDecimal.valueOf(4), 1, RoundingMode.HALF_UP);
            sb.append(avg + " ");
        }

        sb.append("\n");
        // 세로 평균
        for (int i = 0; i < 4; i++) {
            BigDecimal sum = new BigDecimal("0");
            for (int j = 0; j < 2; j++) {
                BigDecimal a = new BigDecimal(String.valueOf(arr[j][i]));
                sum = sum.add(a);
            }
            BigDecimal avg = sum.divide(BigDecimal.valueOf(2), 1, RoundingMode.HALF_UP);
            sb.append(avg + " ");
        }

        sb.append("\n");
        // 전체 평균
        BigDecimal sum = new BigDecimal("0");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                BigDecimal a = new BigDecimal(String.valueOf(arr[i][j]));
                sum = sum.add(a);

            }
        }
        BigDecimal avg = sum.divide(BigDecimal.valueOf(8), 1, RoundingMode.HALF_UP);
        sb.append(avg + " ");

        bw.write(sb.toString());
        bw.flush();
        bw.close();
        br.close();
    }
}