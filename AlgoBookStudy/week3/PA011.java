import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PA011 {
     public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine().trim());
        int[] stack = new int[n];
        int top = 0;
        int next = 1;

        boolean possible = true;

        for (int i = 0; i < n; i++) {
            int target = Integer.parseInt(br.readLine().trim());

            while (next <= target) {
                stack[top++] = next++;
                System.out.println("+");
            }

            if (top == 0 || stack[top - 1] != target) {
                possible = false;
                break;
            }

            top--;
            System.out.println("-");
        }

        if (!possible) {
            System.out.println("NO");
        }
    }
}
