#include <stdio.h>
#include <stdlib.h>
#include <pthread.h>

volatile int counter = 0;
int loops;

void *worker(void *arg) {
    for (int i = 0; i < loops; i++) {
        counter++;
    }
    return NULL;
}

int main(int argc, char *argv[]) {
    if (argc != 2) {
        fprintf(stderr, "Penggunaan: ./thread <jumlah_loop>\n");
        exit(1);
    }

    loops = atoi(argv);
    pthread_t p1, p2;

    printf("Nilai awal counter : %d\n", counter);

    // Create two parallel threads
    pthread_create(&p1, NULL, worker, NULL);
    pthread_create(&p2, NULL, worker, NULL);

    // Wait for both threads to finish
    pthread_join(p1, NULL);
    pthread_join(p2, NULL);

    printf("Nilai akhir counter: %d\n", counter);
    return 0;
}