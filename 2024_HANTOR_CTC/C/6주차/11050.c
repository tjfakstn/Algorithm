#include <stdio.h>

unsigned long long factorial(int n) {
    if(n==0 || n==1) {
        return 1;
    }
    else {
        return n * factorial(n-1);
    }
}

int main() {
    int n, k;

    scanf("%d %d", &n, &k);
    int n_fac = factorial(n);
    int k_fac = factorial(k);
    int nSubk_fac = factorial(n-k);

    if(0 <= k <=n) {
        printf("%d", n_fac/(k_fac*nSubk_fac));
    }
    else if (k<0) {
        printf("%d", 0);
    }
    else if (k>n) {
        printf("%d", 0);
    }

    return 0;
}