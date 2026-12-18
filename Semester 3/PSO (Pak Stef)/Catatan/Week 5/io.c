#include <stdio.h>
#include <unistd.h>
#include <assert.h>
#include <fcntl.h>
#include <sys/types.h>
#include <sys/stat.h>

int main(int argc, char *argv[]) {
    // Open or create /tmp/file
    int fd = open("/tmp/file", O_WRONLY | O_CREAT | O_TRUNC, S_IRWXU);
    assert(fd > -1);

    // Write string using low-level write system call
    int rc = write(fd, "hello world\n", 12);
    assert(rc == 12);

    // Close file descriptor
    close(fd);
    return 0;
}