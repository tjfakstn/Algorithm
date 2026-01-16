import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.StringTokenizer;

public class PA2693 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());
        int[] resultArr = new int[T];

        for(int i=0; i<T; i++) {
            int[] arr = new int[10];
            st = new StringTokenizer(br.readLine());

            for(int j=0; j<10; j++) {
                arr[j] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(arr);

            resultArr[i] = arr[7];
        }

        for(int i=0; i<T; i++) {
            System.out.println(resultArr[i]);
        }

        br.close();
    }    
}
