import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class PA2960 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        ArrayList<Integer> arrayList = new ArrayList<>();

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        for(int i=2; i<=n; i++) {
            arrayList.add(i);
        }

        int p = arrayList.get(0);
        int idx = 0;
        for(int i=0; i<k-1; i++) {
            if(idx <= arrayList.size()) {
                arrayList.remove(idx);
                idx += p - 1;
            }
            else {
                idx = 0;
                p = arrayList.get(0);
            }
        }

        System.out.println(arrayList.get(idx));

        br.close();
    }
}
