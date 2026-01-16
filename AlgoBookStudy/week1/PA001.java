package week1;

import java.util.Scanner;

public class PA001 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N;

        N = in.nextInt();
        int[] arr = new int[N];

        for(int i=0; i<N; i++) {
            arr[i] = in.nextInt();
        }
    }   
}
