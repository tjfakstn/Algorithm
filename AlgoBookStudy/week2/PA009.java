import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class PA009 {
    static int idx(char c) {
        switch (c) {
            case 'A': return 0;
            case 'C': return 1;
            case 'G': return 2;
            default:  return 3; // 'T'
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int S = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());

        char[] dna = br.readLine().toCharArray();

        st = new StringTokenizer(br.readLine());
        int[] need = new int[4];
        for (int i = 0; i < 4; i++) need[i] = Integer.parseInt(st.nextToken());

        int[] cnt = new int[4];
        int ok = 0;
        for (int i = 0; i < 4; i++) if (need[i] == 0) ok++;

        // 초기 윈도우 [0, P-1]
        for (int i = 0; i < P; i++) {
            int id = idx(dna[i]);
            cnt[id]++;
            if (cnt[id] == need[id]) ok++;
        }

        int ans = (ok == 4) ? 1 : 0;

        // 슬라이딩
        for (int r = P; r < S; r++) {
            int add = idx(dna[r]);
            int rem = idx(dna[r - P]);

            // 나가는 문자 처리
            if (cnt[rem] == need[rem]) ok--;
            cnt[rem]--;

            // 들어오는 문자 처리
            cnt[add]++;
            if (cnt[add] == need[add]) ok++;

            if (ok == 4) ans++;
        }

        System.out.println(ans);
    }
}
