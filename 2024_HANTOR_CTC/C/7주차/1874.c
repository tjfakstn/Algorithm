#include <stdio.h>

#define SIZE 100001

typedef struct stack
{
    int data[SIZE];
    int top;
} stack;

void init(stack* s) {
    s->top = -1;
}

int isEmpty(stack* s) {
    return s->top == -1;
}

int isFull(stack* s) {
    return s->top == SIZE-1;
}

void push(stack* s, int e) {
    if(isFull(s)) {
        printf("STACK IS OVERFLOW\n");
    }
    else {
        s->top++;
        s->data[s->top] = e;
    }
}

int pop(stack* s) {
    if(isEmpty(s)) {
        printf("STACK IS EMPTY\n");
        return -1;
    }
    else {
        int e = s->data[s->top];
        s->top--;
        return e;
    }
}
int main() {
    int n, sequence[SIZE];
    stack s;

    init(s);

    scanf("%d", &n);
    for(int i=0; i<n; i++) {
        scanf("%d", &sequence[i]);
    }

    
}