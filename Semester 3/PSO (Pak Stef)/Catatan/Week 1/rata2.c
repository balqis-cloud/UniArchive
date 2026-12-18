#include <stdio.h>
// baginya 3.0 biar bisa jadi pecahan
int main(void){
    int bil1, bil2, bil3;
    float rata2;
    printf("Ketik tiga bilangan bulat: \n");
    scanf("%d%d%d", &bil1, &bil2, &bil3);
    rata2 = (bil1+bil2+bil3)/3.0;
    printf("Hasil rata-rata: %.2f\n", rata2);
    return 0;
}