import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class PA6884 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        ArrayList arrayList = new ArrayList<>();
        int t = Integer.parseInt(st.nextToken());

        for(int i=0; i<t; i++) {
            st = new StringTokenizer(br.readLine());
            while(st.hasMoreTokens()) {
                arrayList.get(Integer.parseInt(st.nextToken()));
            }

            for(int j=0; i<arrayList.size(); i++) {
                
            }
        }
    }

    public static int primeCheck() {
        return 0;
    }
}
