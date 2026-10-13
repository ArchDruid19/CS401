#include <stdio.h>
#include <stdint.h>

void groupBy16();
int oneComplementSum16bit(int groups[], int length);

int main()
{
    char testStr[] = "TEST";
    int strLen = sizeof(testStr) / sizeof(testStr[0]);
    int reps = strLen / 2;
    int groups[reps];

    int i = 0;
    int j = 0;
    
    while (i < reps)
    {
        int firstASCII = (int)testStr[j];
        int secondASCII = (int)testStr[j + 1];

        // Bit shift right 8 bits to make room for the
        // second ASCII value that sits at the start,
        // then OR (add) the second ASCII value to fill
        // the lower 8 bits
        int combinedASCII = (firstASCII << 8) | secondASCII;
        groups[i] = combinedASCII;

        printf("%d %d %d\n", firstASCII, secondASCII, combinedASCII);
        i++;
        j += 2;
    }

    int total = oneComplementSum16bit(groups, reps);
    int oneCompTotal = (~total) & UINT16_MAX;

    printf("%d:%d\n", total, oneCompTotal);
    return 0;
}

void groupBy16()
{
}

int oneComplementSum16bit(int groups[], int length)
{
    int total = 0;
    for(int i = 0; i < length; i++) 
    {
        total += groups[i];
        if (total > UINT16_MAX)
        {
            total = (total - (UINT16_MAX + 1)) + 1;
        }
    }

    return total;
}
