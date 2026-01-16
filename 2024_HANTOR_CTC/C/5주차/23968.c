#include <stdio.h>

#define SIZE 10000
int main() {
    int n, k, cnt = 0, tmp;
    int arr[SIZE];
    scanf("%d %d", &n, &k);

    for(int i=0; i<n; i++) {
        scanf("%d", &arr[i]);
    }

    for(int i=0; i<n-1; i++) {
        for(int j=0; j<n-1-i; j++) {
            if(arr[j+1] < arr[j]) {
                tmp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = tmp;
                cnt++;
                // printf("count? : %d\n", cnt);
                // printf("which sort? : %d, %d\n", arr[j], arr[j+1]);
                // printf("-----------------------\n");
                if(cnt == k) printf("%d %d", arr[j], arr[j+1]);
            }
        }
    }

    if(cnt < k) printf("-1");

    return 0;
}