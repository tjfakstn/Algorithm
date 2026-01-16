#include <stdio.h>

int main() {
    int testCase, nationNum, flights, a, b;

    scanf("%d", &testCase);

    while(testCase--) {
        scanf("%d %d", &nationNum, &flights);

        for(int j=0; j<flights; j++) {
            scanf("%d %d", &a, &b);
        }
        printf("%d\n", nationNum-1);
    }
    
    return 0;
}