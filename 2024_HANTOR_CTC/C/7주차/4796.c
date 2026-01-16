#include <stdio.h>

int main() {
    int l, p, v;
    int cnt = 0;
    int canUse = 0;

    while(1) {
        scanf("%d %d %d", &l, &p, &v);

        if(l == 0 && p == 0 && v == 0) return 0;
        else {
            cnt++;
            canUse = (v/p*l);
            v = v%p;
            if(v<l) canUse += v;
            else canUse += l;
            printf("Case %d: %d\n", cnt, canUse);
       }    
    }
} 
