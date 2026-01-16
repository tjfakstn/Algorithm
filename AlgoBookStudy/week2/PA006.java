import java.util.Scanner;

public class PA006 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        int cnt = 1;
        int sum = 1;
        int end = 1;
        int start = 1;

        while(end != N) {
            if(sum == N) {
                cnt++;
                end++;
                sum = sum + end;
            }
            else if(sum < N) {
                end++;
                sum = sum + end;
            }
            else if(sum > N) {
                sum = sum - start;
                start++;
            }
        }

        System.out.println(cnt);
    }
}
