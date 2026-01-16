#include <stdio.h>
#include <stdlib.h>
#include <string.h>

typedef struct pokemon
{
    int index;
    char name[21];
} pokemon;

int compare(const void *first, const void *second) {
    pokemon* cpfirst = (pokemon*)first;
    pokemon* cpsecond = (pokemon*)second;
    return strcmp(cpfirst->name, cpsecond->name);
}

int binarySearch(pokemon* pokemon, char* pokeName, int start, int end) {
    int s = start;
    int e = end;
    while(s<=e) {
        int mid = (s+e)/2;
        if(strcmp(pokemon[mid].name, pokeName) > 0) s = mid-1;
        else if(strcmp(pokemon[mid].name, pokeName) < 0) e = mid+1;
        else return mid;
    }

    return 0;
}

int main() {
    int n, m;
    char question[21];
    scanf("%d %d", &n, &m);

    pokemon* pokedex = (pokemon*)malloc(sizeof(pokemon) * n);
    pokemon* pokedex_forSort = (pokemon*)malloc(sizeof(pokemon) * n);

    for(int i=0; i<n; i++) {
        pokedex[i].index = pokedex_forSort[i].index = i + 1;
        scanf("%s", pokedex[i].name);
        strcpy(pokedex_forSort[i].name, pokedex[i].name);
    }

    qsort(pokedex_forSort, n, sizeof(pokemon), compare);

    for(int i=0; i<m; i++) {
        scanf("%s", question);
        getchar();
        if(question[0] <= 57) {
            int idx = atoi(question);
            printf("%s\n", pokedex[idx-1].name);
        }
        else {
            int idx = binarySearch(pokedex_forSort, question, 0, n-1);
            printf("%d\n", pokedex_forSort[idx].index);
        }
    }

    free(pokedex);
    free(pokedex_forSort);

    return 0;
}