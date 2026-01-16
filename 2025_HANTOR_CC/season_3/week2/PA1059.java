import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class PA1059 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int L = Integer.parseInt(br.readLine());
        int[] S = new int[L];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < L; i++) S[i] = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(br.readLine());

        Arrays.sort(S);

        if (Arrays.binarySearch(S, n) >= 0) {
            System.out.println(0);
            return;
        }

        int i = 0;
        while (i < L && S[i] < n) i++;
        if (i == L) { 
            System.out.println(0);
            return;
        }
        int R = S[i];
        int Lval = (i == 0) ? 0 : S[i - 1];

        int ans = (n - Lval) * (R - n) - 1;
        System.out.println(ans);
        br.close();
    }
}