import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class PA15815 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Stack<Integer> stack = new Stack<>();
        char[] inputNum = br.readLine().toCharArray();

        for(char input : inputNum) {
            if(Character.isDigit(input)) {
                stack.push(input - '0');
            }
            else {
                int append1 = stack.pop();
                int append2 = stack.pop();

                switch (input) {
                    case '+':
                        stack.push(append2+append1);
                        break;
                
                    case '-':
                        stack.push(append2-append1);
                        break;

                    case '*':
                        stack.push(append2*append1);
                        break;

                    case '/':
                        stack.push(append2/append1);
                        break;
                }

            }
        }

        System.out.println(stack.pop());
        br.close();
    }
}
