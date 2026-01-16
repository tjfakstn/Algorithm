import java.util.Scanner;
import java.util.Stack;


public class Problem02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalNum = sc.nextInt();
        int totalSum = 0;
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i < totalNum; i++) {
            int inputNum = sc.nextInt();
            
            if(inputNum == 0) {
                stack.pop();
            }
            else {
                stack.push(inputNum);
            }
        }
        while(!stack.isEmpty()) {
            totalSum += stack.pop();
        }

        System.out.println(totalSum);
    }
}
