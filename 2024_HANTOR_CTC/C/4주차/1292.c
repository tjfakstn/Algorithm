#include <stdio.h>

#define SIZE 1001

int main () {
    int sequence[SIZE];
    int start, finish;
    int flag = 1;
    int sum = 0;
    int idx = 0;

    scanf("%d %d", &start, &finish);

    for(int i=0; i<finish; i++) {
        for(int j=0; j<flag; j++) {
            sequence[idx] = flag;
            if(idx>SIZE) break;
            idx++;
        }
        flag++;
    }

    for(int i=start-1; i<finish; i++) {
        sum += sequence[i];
    }

    printf("%d", sum);

    return 0;
}