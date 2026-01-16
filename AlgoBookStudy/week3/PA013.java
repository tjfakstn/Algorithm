import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class PA013 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Queue<Integer> intQueue = new LinkedList<>();
        
        int n = in.nextInt();

        for(int i=1; i<=n; i++) {
            intQueue.add(i);
        }

        for(int i=0; i<n-1; i++) {
            intQueue.remove();
            int temp = intQueue.poll();
            intQueue.add(temp);
        }

        System.out.println(intQueue.poll());
    }   
}
