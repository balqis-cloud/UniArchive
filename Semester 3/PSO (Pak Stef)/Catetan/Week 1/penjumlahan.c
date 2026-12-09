#include <stdio.h>

int main1(void) {
    int bil1, bil2, bil3;
    printf("Ketik tiga bilangn bulat: \n");
    scanf("%d%d%d", &bil1, &bil2, &bil3); // %d --> bil bulat
    printf("Hasil Penjumlahan: %d\n", bil1+bil2+bil3);
    return 0;
}