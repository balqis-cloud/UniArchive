#include <stdio.h>
#include <unistd.h>
#include <sys/wait.h>

int main(void) {
    int child_status;
    char *args[] = {"/bin/ls", "-l", NULL};

    if (fork() == 0) {
        // Child process executes 'ls -l'
        execv(args, args);
    } else {
        // Parent process waits for child to complete
        wait(&child_status);
        printf("Proses anak telah selesai dieksekusi.\n");
    }
    return 0;
}