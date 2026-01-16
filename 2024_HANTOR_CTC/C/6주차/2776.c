#include <stdio.h>
#include <stdlib.h>

#define SIZE 1000001

// int compare(const void* a, const void* b) {
//     return (*(int*)a - *(int*)b);
// }

int static compare (const void* first, const void* second)
{
    if (*(int*)first > *(int*)second)
        return 1;
    else if (*(int*)first < *(int*)second)
        return -1;
    else
        return 0;
}

int binarySearch(int data[], int n, int key) {
    int low = 0, high = n-1;
    int mid;

    while(low <= high) {
        mid = (low + high) / 2;
        if(key == data[mid]) {
            return 1;
        }
        else if(key < data[mid]) {
            high = mid -1;
        }
        else if (key > data[mid]) {
            low = mid + 1;
        }
    }

    return 0;
}

int main() {
    int t, n, m;
    int note_1[SIZE];

    scanf("%d", &t);

    while(t--) {
        scanf("%d", &n);
        for(int i=0; i<n; i++) {
            scanf("%d", &note_1[i]);
        }
        qsort(note_1, n, sizeof(int), compare);

        scanf("%d", &m);
        for(int i=0; i<m; i++) {
            int note_2 = 0;
            scanf("%d", &note_2);
            printf("%d\n", binarySearch(note_1, n, note_2));
        }
    }

    return 0;
}