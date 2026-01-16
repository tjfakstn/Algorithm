    import java.io.BufferedReader;
    import java.io.IOError;
    import java.io.IOException;
    import java.io.InputStreamReader;
    import java.util.Arrays;
    import java.util.StringTokenizer;

    public class PA008 {
        public static void main(String[] args) throws IOException {   
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int N = Integer.parseInt(br.readLine());
            int cnt = 0;
            Long[] arr = new Long[N];
            StringTokenizer st = new StringTokenizer(br.readLine());


            for(int k=0; k<N; k++) {
                arr[k] = Long.parseLong(st.nextToken());
            }

            Arrays.sort(arr);

            for(int k=0; k<N; k++) {
                int i = 0, j = N - 1;

                while(i < j) {
                    Long temp = arr[i] + arr[j];
                    
                    if(temp > arr[k]) j--;
                    else if(temp < arr[k]) i++;
                    else {
                        if(i != k && j != k) {
                            cnt++;
                            break;
                        }
                        else if(i == k) i++;
                        else j--;
                    }
                }
            }

            System.out.println(cnt);

            br.close();
        }
    }
