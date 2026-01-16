import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class PA22864 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken()); 
        int B = Integer.parseInt(st.nextToken()); 
        int C = Integer.parseInt(st.nextToken()); 
        int M = Integer.parseInt(st.nextToken()); 

        int fatigue = 0; // 현재 피로도
        int work = 0;    // 한 일의 양

        for (int hour = 0; hour < 24; hour++) {
            // 일할 수 있나?
            if (fatigue + A <= M) {
                fatigue += A;
                work += B;
            } else {
                // 쉬기
                fatigue -= C;
                if (fatigue < 0) fatigue = 0;
            }
        }

        System.out.println(work);
    }
}
