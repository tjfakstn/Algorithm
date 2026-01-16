
import java.util.Arrays;
import java.util.Scanner;

public class PA007 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N, M, cnt = 0;
        int left, right;

        N = in.nextInt();
        left = 0;
        right = N-1;

        int[] arr = new int[N];
        M = in.nextInt();

        for(int i=0; i<N; i++) {
            arr[i] = in.nextInt();
        }

        Arrays.sort(arr);

        while(left < right) {
            int temp = arr[left] + arr[right];
            if(temp == M) {
                cnt++;
                left++;
                right--;
            }
            else if(temp < M) left++;
            else right--;
        }

        System.out.println(cnt);
    } 
}
