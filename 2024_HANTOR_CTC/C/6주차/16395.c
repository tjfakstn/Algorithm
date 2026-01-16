#include <stdio.h>

int main() {
    long long int n, k, bunMo = 1, bunJa = 1;

    scanf("%lld %lld", &n, &k);
    n--;
    k--;

    for(long long int i=n; i>n-k; i--) {
        bunJa *= i;
    }

    for(long long int i=k; i>0; i--) {
        bunMo *= i;
    }
    printf("bunmo : %lld\n", bunMo);

    printf("%lld", bunJa/bunMo);

    return 0;
}

