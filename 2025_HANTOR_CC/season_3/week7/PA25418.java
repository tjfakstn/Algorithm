import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PA25418 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int calCnt = 0;

        while(k != a) {
            if(k%2 == 0 && k/2 >= a) k = k / 2;
            else k = k - 1;
            calCnt++;
        }

        System.out.println(calCnt);
    }
}
