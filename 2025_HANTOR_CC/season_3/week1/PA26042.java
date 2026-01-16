    import java.io.BufferedReader;
    import java.io.InputStreamReader;
    import java.util.LinkedList;
    import java.util.Queue;
    import java.util.StringTokenizer;

    public class PA26042 {
        public static void main(String[] args) throws Exception {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            int n = Integer.parseInt(br.readLine());
            int maxWaitNum = 0;
            int maxWaitStudent = 100000;
            Queue<Integer> waitQueue = new LinkedList<>();

            for(int i=0; i<n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int type = Integer.parseInt(st.nextToken());

                if(type == 1) {
                    int studentNum = Integer.parseInt(st.nextToken());
                    waitQueue.add(studentNum);

                    if(waitQueue.size() > maxWaitNum) {
                        maxWaitNum = waitQueue.size();
                        maxWaitStudent = studentNum;
                    }

                    if(waitQueue.size() == maxWaitNum) {
                        if(studentNum < maxWaitStudent) {
                            maxWaitStudent = studentNum;
                        }
                    }
    
                }
                else {
                    waitQueue.remove();
                }
            }

            System.out.println(maxWaitNum + " " + maxWaitStudent);
            br.close();
        }
    }
