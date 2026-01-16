#include <stdio.h>

#define SIZE 1001

int main () {
    int n, k;
    int p = 2;
    int num[SIZE];
    int deletedNum[SIZE] = {0};
    int idx = 0;;

    scanf("%d %d", &n, &k);

    for(int i=2; i<=n; i++) {
        num[i] = i;
    }    

    for(int i=0; i<n-1; i++) {
        for(int j=2; j<=n; j++) {
            if(num[j]%p == 0 && num[j] != 0) {
                deletedNum[idx] = num[j];
                num[j] = 0;
                idx++;
            }
        }

        for(int j=2; j<=n; j++) {
            if(num[j] != 0) {
                p = num[j];
                break;
            }
        }
    }

    printf("%d", deletedNum[k-1]);
    
    return 0;
}

