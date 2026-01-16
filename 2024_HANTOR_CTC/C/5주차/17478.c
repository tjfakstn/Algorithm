#include <stdio.h>

void whatIsJAEGUI(int n);

void heyheyListen(int n);

void JAEGUIisCallmyself(int n);

void spaceBar(int n);

void answer(int n);

int repeat = 0;

int main() {
    int n;

    scanf("%d", &n);

    printf("어느 한 컴퓨터공학과 학생이 유명한 교수님을 찾아가 물었다.\n");

    whatIsJAEGUI(n);

    return 0;
}

void whatIsJAEGUI(int n) {

    spaceBar(n);
    if(repeat < n) {
        printf("\"재귀함수가 뭔가요?\"\n");
        heyheyListen(n);
    }
    else if(repeat == n) {
        printf("\"재귀함수가 뭔가요?\"\n");
        JAEGUIisCallmyself(n);
    }
}

void heyheyListen(int n) {
    
    spaceBar(n);
    printf("\"잘 들어보게. 옛날옛날 한 산 꼭대기에 이세상 모든 지식을 통달한 선인이 있었어.\n");
    spaceBar(n);
    printf("마을 사람들은 모두 그 선인에게 수많은 질문을 했고, 모두 지혜롭게 대답해 주었지.\n");
    spaceBar(n);
    printf("그의 답은 대부분 옳았다고 하네. 그런데 어느 날, 그 선인에게 한 선비가 찾아와서 물었어.\"\n");

    repeat++;
    whatIsJAEGUI(n);
}

void spaceBar(int n) {
    if(repeat<=n) {
        for(int i=0; i<repeat; i++) {
            printf("____");
        }
    }
    else if (repeat == n) {
        for(int i=0; i<repeat; i++) {
            printf("____");
        }
    }
}

void JAEGUIisCallmyself(int n) {
    spaceBar(n);
    printf("\"재귀함수는 자기 자신을 호출하는 함수라네\"\n");
    answer(n);
}

void answer(int n) {
    if(repeat != 0) {
        spaceBar(n);
        printf("라고 답변하였지.\n");
        repeat--;
        answer(n);
    }
    else {
        printf("라고 답변하였지.");
    }
}