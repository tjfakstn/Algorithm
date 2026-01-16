import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PA10451 {
    static int adjArr[];
    static boolean hasCycle[];
    static int cycleCnt;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        cycleCnt = 0;

        for(int i=0; i<t; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            
            adjArr = new int[n+1];
            hasCycle = new boolean[n+1];

            st = new StringTokenizer(br.readLine());
            for(int j=1; j<=n; j++) {
                adjArr[j] = Integer.parseInt(st.nextToken());
            }

            for(int j=1; j<=n; j++) {
                if(!hasCycle[j]) {
                    dfs(j);
                    cycleCnt++;
                }
            }
            
            System.out.println(cycleCnt);
        }
        br.close();
    }

    public static void dfs(int start) {
        hasCycle[start] = true;

        int next = adjArr[start];   
        if(!hasCycle[next]) {
            dfs(adjArr[start]);
        }
    }
}

