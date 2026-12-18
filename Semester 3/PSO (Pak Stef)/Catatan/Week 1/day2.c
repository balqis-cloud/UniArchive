#include <stdio.h>

int main(void){
    int i1, i2, sum;

    printf("Ketik integer pertama: ");
    scanf("%d", &i1);
    printf("Ketik integer kedua: ");
    scanf("%d", &i2);

    sum = i1 + i2;
    
    printf("sum: %d\n", sum);
    return 0;
}