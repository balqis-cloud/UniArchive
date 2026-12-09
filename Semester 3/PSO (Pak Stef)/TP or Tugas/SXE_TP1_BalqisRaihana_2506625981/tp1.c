/* tp1.c 
Setelah dilengkapi, program C berikut di-compile menjadi file executable tp1 dalam direktori
lokal. Program ini berlaku sebagai program utama yang membuat proses anak (child process)
dengan fungsi fork. Proses anak ini akan menjalankan program iSort yang dibuat nanti (lihat di
bawah). Proses induk (parent process) akan menunggu sampai proses anak selesai.
*/

#include <stdlib.h>
#include <stdio.h>
#include <unistd.h>
#include <sys/wait.h>

int main(int argc, char *argv[]) {
    pid_t pid;
    pid = fork(); // membuat proses anak (child process)
    
    if (pid < 0) {
        // fork gagal: tidak ada child process yang dibuat
        fprintf(stderr, "Fork failed\n");
        return 1;
    }
    else if (pid == 0) {
        // ===== CHILD PROCESS =====
        // Proses anak menggantikan dirinya dengan program iSort
        // menggunakan execl (suffix "l" = list argumen).
        // Argumen: path program, nama program (argv[0]), lalu NULL sebagai terminator.
        execl("./iSort", "iSort", NULL);
        
        // Jika execl berhasil, baris di bawah TIDAK akan pernah dieksekusi.
        // Jika sampai ke sini, berarti execl gagal.
        perror("execl failed");
        exit(EXIT_FAILURE);
        /* 
        list = suffix "l"   -> execl  (argumen diberikan satu per satu sebagai list)
        vector = suffix "v" -> execv  (argumen diberikan sebagai array/vector)
        path = suffix "p"   -> execlp / execvp (mencari program di PATH)
        */ 
    }
    else {
        // ===== PARENT PROCESS =====
        // pid > 0 berarti ini adalah proses induk.
        // wait(NULL) membuat parent menunggu (block) sampai child selesai,
        // lalu mengambil status terminasi child (NULL = tidak butuh status).
        wait(NULL); // parent process pause/menunggu sampai child process selesai
        printf("Child process complete\n");
    }

    return 0;
}