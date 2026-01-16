#include <stdio.h>
#include <string.h>
#include <stdlib.h>

int main() {
    int PSnum;
    int checkPair = 0;

    scanf("%d", &PSnum);

    for(int i=0; i<PSnum; i++) {
        char PS[101];
        scanf("%s", PS);
    
        for(int j=0; j<strlen(PS); j++) {
            if(PS[j] == '(')
                checkPair++;
            else
                checkPair--;
            if(checkPair<0) {
                printf("NO");
                break;
            }
        }
        if(checkPair == 0 )
            printf("YES");
        else   
            printf("NO");
    }

    return 0;
}