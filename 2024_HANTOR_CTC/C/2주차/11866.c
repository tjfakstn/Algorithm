#include <stdio.h>
#include <stdlib.h>

#define SIZE 1001

typedef int element;

typedef struct 
{
    element data[SIZE];
    int rear, front;
} Queue;

void init(Queue *q) {
    q->rear = q->front = 0;
}

void enQueue(Queue *q, element e) {
    q->rear = (q->rear + 1) % SIZE;
    q->data[q->rear] = e;
}

element deQueue(Queue *q) {
    q->front = (q->front + 1) % SIZE;
    return q->data[q->front];
}


int main() {
    int n = 0;
    int k = 0;
    int tmp;
    Queue yspsQ;
    init(&yspsQ);
    scanf("%d %d", &n, &k);
  
    for(int i=1; i<=n; i++) {
        enQueue(&yspsQ, i);
    }

    printf("<");
    for(int i=0; i<n; i++) {
        for(int j=0; j<k-1; j++) {
            tmp = deQueue(&yspsQ);
            enQueue(&yspsQ, tmp);
        }
        tmp = deQueue(&yspsQ);
        if(yspsQ.rear == yspsQ.front) {
            printf("%d", tmp);
        }
        else {
            printf("%d, ", tmp);
        }
    }
    printf(">");
}