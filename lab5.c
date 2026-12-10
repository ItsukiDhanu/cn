
#include <stdio.h>

int main() {
    int w, n, frames[50];

    printf("Enter window size: ");
    scanf("%d", &w);

    printf("Enter number of frames: ");
    scanf("%d", &n);

    printf("Enter frames: ");
    for (int i = 0; i < n; i++)
        scanf("%d", &frames[i]);

    printf("\nFrames transmission:\n");

    for (int i = 0; i < n; i++) {
        printf("%d ", frames[i]);

        if ((i + 1) % w == 0 || i == n - 1)
            printf("\nAcknowledgement received\n\n");
    }

    return 0;
}
