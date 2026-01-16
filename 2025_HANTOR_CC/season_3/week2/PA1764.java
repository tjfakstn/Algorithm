
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class PA1764 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int count = 0;

        Set<String> set = new HashSet<>();

        for(int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            set.add(st.nextToken());
        }

        ArrayList<String> arrayList = new ArrayList<>();
        for(int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            String temp = st.nextToken();
            if(set.contains(temp)) {
                arrayList.add(temp);
            }
        }

        Collections.sort(arrayList);

        System.out.println(arrayList.size());
        for(String s : arrayList) {
            System.out.println(s);
        }

        br.close();
    }
}
