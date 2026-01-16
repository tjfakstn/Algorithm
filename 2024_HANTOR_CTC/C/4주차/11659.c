#include <stdio.h>

#define SIZE 100001

int main () {
    int n, m, i, j;
    int partialSumArr[SIZE] = {0};

    scanf("%d %d", &n, &m);

    for(int i=0; i<n; i++) {
        scanf("%d", &partialSumArr[i]);
    }

    for(int i=1; i<n; i++) {
        partialSumArr[i] = partialSumArr[i] + partialSumArr[i-1];
    }

    for(int k=0; k<m; k++) {
        scanf("%d %d", &i, &j);
        printf("%d\n", partialSumArr[j-1] - partialSumArr[i-2]);
    }

    return 0;
}