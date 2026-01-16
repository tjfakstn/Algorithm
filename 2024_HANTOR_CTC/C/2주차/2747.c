#include <stdio.h>

int main() {
    int Fnum[46] = {0};
    Fnum[0] = 0;
    Fnum[1] = 1;
    int repeat;

    scanf("%d", &repeat);

    for(int i=2; i<=repeat; i++) {
        Fnum[i] = Fnum[i-1] + Fnum[i-2];
    }

    printf("%d", Fnum[repeat]);

    return 0;
}