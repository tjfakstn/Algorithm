#include <stdio.h>
#include <string.h>

int main () {
    int n, p;
    scanf("%d", &n);

    for(int i=0; i<n; i++) {
        int price = 0;
        char name[21];
        int maxPrice = 0;
        char selectedName[21];

        scanf("%d", &p);
        for(int j=0; j<p; j++) {
            scanf("%d %s", &price, name);

            if(price > maxPrice) {
                maxPrice = price;
                strcpy(selectedName, name);
            }
        }

        printf("%s\n", selectedName);
    }

    return 0;
}