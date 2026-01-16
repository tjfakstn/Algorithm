#include <stdio.h>
#include <stdlib.h>

#define SIZE 100001

int static compare (const void* first, const void* second)
{
    if (*(int*)first > *(int*)second)
        return 1;
    else if (*(int*)first < *(int*)second)
        return -1;
    else
        return 0;
}

int main() {
    int n, num[SIZE];

    scanf("%d", &n);

    for(int i=0; i<n; i++) {
        scanf("%d", &num[i]);
    }
    qsort(num, n, sizeof(int), compare);

    for(int i=0; i<n; i++) {
        if(num[i]!=num[i+1]) {
            printf("%d ", num[i]);
        }
    }

    return 0;

    
}   