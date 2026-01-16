import java.util.*;

public class PA02 {

    static final String[] CODE_TABLE = {
        "0000000", // A
        "0011111", // B
        "0100111", // C
        "0111001", // D
        "1001100", // E
        "1010010", // F
        "1101011", // G
        "1111110"  // H
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();         // 문자 개수
        String message = sc.next();   // 이진 문자열

        StringBuilder result = new StringBuilder();

        // 입력 길이 검증
        if (message.length() != N * 7) {
            System.out.println("입력 오류: 문자열 길이가 맞지 않습니다.");
            return;
        }

        for (int i = 0; i < N; i++) {
            String chunk = message.substring(i * 7, (i + 1) * 7);
            char decoded = decode(chunk);

            if (decoded == '?') {
                System.out.println(i + 1); // 1-based index
                return;
            }

            result.append(decoded);
        }

        System.out.println(result);
    }

    // 7자리 문자열을 문자로 변환
    private static char decode(String s) {
        for (int i = 0; i < CODE_TABLE.length; i++) {
            if (hammingDistance(s, CODE_TABLE[i]) <= 1) {
                return (char)('A' + i);
            }
        }
        return '?'; // 디코딩 실패
    }

    // 해밍 거리 계산 (다른 비트 수)
    private static int hammingDistance(String a, String b) {
        int diff = 0;
        for (int i = 0; i < 7; i++) {
            if (a.charAt(i) != b.charAt(i)) diff++;
        }
        return diff;
    }
}
