import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class PA27160 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int cardNum = Integer.parseInt(br.readLine());
        HashMap<String, Integer> cardMap = new HashMap<>();

        for(int i=0; i<cardNum; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String fruitName = st.nextToken();
            int fruitNum = Integer.parseInt(st.nextToken());

            if(cardMap.containsKey(fruitName)) {
                cardMap.replace(fruitName, cardMap.get(fruitName) + fruitNum);
            }
            else {
                cardMap.put(fruitName, fruitNum);
            }
        }

        if(cardMap.containsValue(5)) {
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }

        br.close();
    }
}
