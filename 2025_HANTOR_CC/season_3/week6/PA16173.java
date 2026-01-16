import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PA16173 {
    static int map[][];
    static int visited[][];
    static int n;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        map = new int[n][n];
        visited = new int[n][n];

        for(int i=0; i<n; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j=0; j<n; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
                visited[i][j] = -1;
            }
        }

        boolean success = dfs(0, 0);

        if(success) System.out.println("HaruHaru");
        else System.out.println("Hing");

        br.close();
    }

    public static boolean dfs(int x, int y) {
        if(x >= n || y >= n || visited[x][y] == 1) {
            return false;
        }

        if(map[x][y] == -1) {
            return true;
        }

        visited[x][y] = 1;
        int nextPosition = map[x][y];
        return dfs(x + nextPosition, y) || dfs(x, y + nextPosition);
    }
}
