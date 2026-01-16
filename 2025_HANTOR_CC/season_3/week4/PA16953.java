import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class PA16953 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());

        int count = 1; // 시작도 1로 센다

        while (B > A) {
            if (B % 10 == 1) {
                // 맨 끝이 1이면 1을 떼기
                B /= 10;
                count++;
            } else if (B % 2 == 0) {
                // 짝수면 2로 나누기
                B /= 2;
                count++;
            } else {
                // 둘 다 안 되면 더 이상 A로 못 감
                break;
            }
        }

        if (B == A) {
            System.out.println(count);
        } else {
            System.out.println(-1);
        }
    }
}
