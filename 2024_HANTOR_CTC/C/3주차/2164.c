#include <stdio.h>

#define SIZE 500001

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
    int n;
    Queue q;
    init(&q);
    
    scanf("%d", &n);

    for(int i=1; i<=n; i++) {
        enQueue(&q, i);
    }
    
    for(int i=0; i<n-1; i++) {
        deQueue(&q);
        int goTorear = deQueue(&q);
        enQueue(&q, goTorear);
    }

    int lastElement = deQueue(&q);
    printf("%d", lastElement);
}