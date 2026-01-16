//Baekjun 1427

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PA017 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String in = br.readLine();

        int array[] = new int[in.length()];

        for(int i=0; i<in.length(); i++) {
            array[i] = in.charAt(i) - '0';
        }

        for(int i=0; i<in.length(); i++) {
            int max = i;
            for(int j=i+1; j<in.length(); j++) {
                if(array[j] > array[max]) {
                    max = j;
                }
            }
            if(array[i] < array[max]) {
                int temp = array[i];
                array[i] = array[max];
                array[max] = temp;
            }
        }

        for(int i=0; i<in.length(); i++) {
            System.out.print(array[i]);
        }
    }
}
