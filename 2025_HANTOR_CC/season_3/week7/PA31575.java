import java.io.BufferedReader;
import java.io.IOError;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PA31575 {    
    static int n;
    static int m;
    static int[][] map;
    static boolean[][] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        
        map = new int[m][n];
        visited = new boolean[m][n];

        for(int i=0; i<m; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<n; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        boolean result = dfs(0, 0);
        if(result) System.out.println("Yes");
        else System.out.println("No");
        
        br.close();
    }

    public static boolean dfs(int start_x, int start_y) {
        if(start_x >= m || start_y >= n || visited[start_x][start_y] || map[start_x][start_y] == 0) {
            return false;
        }

        if(start_x == m-1 && start_y == n-1) return true;

        visited[start_x][start_y] = true;
        return dfs(start_x+1, start_y) || dfs(start_x, start_y+1);
    }
}
