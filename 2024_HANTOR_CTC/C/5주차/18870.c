#include <stdio.h>
#include <stdlib.h>

#define SIZE 1000000

typedef struct data
{
    int num, idx, sortedIdx;
}data;

int compare(const void* a, const void* b) {
    return (*(int*)a - *(int*)b);
}

int main() {
    int n, cnt, max;
    
    scanf("%d", &n);

    data* coordinate = (data*)malloc(sizeof(data) * n);
    int* pressedResult = (int*)malloc(sizeof(int) * n);

    for(int i=0; i<n; i++) {
        scanf("%d", &coordinate[i].num);
        coordinate[i].idx = i;
    }

    qsort(coordinate, n, sizeof(data), compare);

    coordinate[0].sortedIdx = 0;

    for(int i=0; i<n-1; i++) {
        int check = coordinate[i].num;
        if(coordinate[i].num == coordinate[i+1].num) coordinate[i+1].sortedIdx = coordinate[i].sortedIdx;
        else coordinate[i+1].sortedIdx = coordinate[i].sortedIdx + 1;
    }

    for(int i=0; i<n; i++) {
        pressedResult[coordinate[i].idx] = coordinate[i].sortedIdx;
    }

    for(int i=0; i<n; i++) {
        printf("%d ", pressedResult[i]);
    }

    free(coordinate);
    free(pressedResult);
    
    return 0;
}