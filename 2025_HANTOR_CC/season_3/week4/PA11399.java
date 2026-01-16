import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;

public class PA11399 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // 1. 오름차순 정렬
        Arrays.sort(arr);

        int sum = 0;       // 각 사람이 기다린 시간의 합
        int prefix = 0;    // 지금까지의 누적 시간

        // 2. 앞에서부터 누적해서 더하기
        for (int i = 0; i < N; i++) {
            prefix += arr[i];
            sum += prefix;
        }

        System.out.println(sum);
    }
}
