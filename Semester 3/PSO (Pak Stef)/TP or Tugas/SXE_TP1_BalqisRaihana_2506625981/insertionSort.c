/* insertionSort.c 
Program C berikut mengimplementasikan algoritma Insertion Sort untuk mengurutkan
sebuah array yang berisi integer random yang terdiri dari dua digit. Setelah dilengkapi, program
ini di-compile menjadi file executable iSort dalam direktori lokal yang sama dengan tp1.
*/

// The insertion sort algorithm
#define SIZE 10
#include <stdio.h>
#include <stdlib.h>
#include <time.h>

// function prototypes
void insertionSort(int array[], size_t length);
void printPass(int array[], size_t length, int pass, size_t index);

int main(void) {
    int array[SIZE] = {0}; // declare the array of ints to be sorted

    srand(time(NULL)); // set the seed for the rand function

    for (size_t i = 0; i < SIZE; i++) {
        // give each element a random value, between 10 and 99
        array[i] = (rand() % 90) + 10; // TODO
    }

    puts("Unsorted array:");
    
    for (size_t i = 0; i < SIZE; i++) { // print the array
        printf("%d ", array[i]);
    }

    puts("\n");
    
    insertionSort(array, SIZE); // (TODO) sort the array, memanggil fungsi insertion sort

    puts("Sorted array:");

    for (size_t i = 0; i < SIZE; i++) { // print the array
        printf("%d ", array[i]);
    }
    
    puts("");
}

// function that sorts the array
void insertionSort(int array[], size_t length) {
    // loop over length-1 elements
    for (size_t i = 1; i < length; i++) { // (TODO) mulai dari indeks 1 karena elemen ke-0 dianggap sudah terurut
        size_t moveItem = i; // initialize location to place element

        int insert = array[i]; // element to insert, simpan nilai yang akan disisipkan
        
        // search for place to put current element
        while (moveItem > 0 && array[moveItem - 1] > insert) {
            // shift element right one slot
            array[moveItem] = array[moveItem - 1]; // (TODO) geser elemen kiri ke kanan satu slot
            --moveItem;
        }

        array[moveItem] = insert; // place inserted element, letakkan nilai di posisi yang benar
        
        printPass(array, length, i, moveItem);
    }
}

// function that prints a pass of the algorithm
void printPass(int array[], size_t length, int pass, size_t index) {
    printf("After pass %2d: ", pass);

    // output elements till selected item
    for (size_t i = 0; i < index; i++) {
        printf("%d ", array[i]);
    }

    printf("%d* ", array[index]); // indicate the inserted element
    
    // outputting the rest of the array
    for (size_t i = index + 1; i < length; i++) {
        printf("%d ", array[i]);
    }

    printf("%s", "\n "); // for alignment
    
    // indicate amount of array that is already sorted
    for (size_t i = 0; i <= pass; i++) {
        printf("%s", "-- ");
    }

    puts("\n"); // add newline
}