// Buat sebuah program C yang menerima input dua bilangan bulat dan menampilkan hasil modulonya

#include <stdio.h> // h = header file

int main(void) {
    int bil1, bil2;
    printf("Ketik dua bilangn bulat: \n");
    scanf("%d%d", &bil1, &bil2); // %d --> bil bulat
    printf("Hasil modulo: %d\n", bil1%bil2);
    return 0;
} // tanda hasil modulo mengikuti tanda dividend (yang dibagi)