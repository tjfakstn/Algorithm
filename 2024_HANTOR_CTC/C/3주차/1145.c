#include <stdio.h>

int main () {
    int num[5] = {0};
    int result = 1;

    scanf("%d %d %d %d %d", &num[0], &num[1], &num[2], &num[3], &num[4]);

    while(1) {
        int count = 0;
        for(int i=0; i<5; i++) {
            if(result%num[i] == 0) count ++;
        }
        if(count >= 3) break;
        else result ++;
    }

    printf("%d", result);

    return 0;
}

