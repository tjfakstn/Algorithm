#include <stdio.h>
#include <string.h>

int main() {
    char name[101];
    char shortName[101];

    scanf("%s", name);
    shortName[0] = name[0];
    for(int i=0; i<strlen(name); i++) {
        if(name[i] == '-') {
            char forCat[2];
            forCat[0] = name[i+1];
            strcat(shortName, forCat);
        }
    }

    printf("%s", shortName);
    return 0;
}