// LeetCode: Convert 1D Array Into 2D Array
// URL: https://leetcode.com/problems/convert-1d-array-into-2d-array/
// Difficulty: Easy
// Synced by CodeSync AI
#include <stdio.h>
#include <stdlib.h>

int** construct2DArray(int* original, int originalSize, int m, int n, int* returnSize, int** returnColumnSizes) {
    if (originalSize != m * n) {
        *returnSize = 0;
        *returnColumnSizes = NULL;
        return NULL;
    }

    int** result = (int**)malloc(m * sizeof(int*));
    *returnSize = m;
    *returnColumnSizes = (int*)malloc(m * sizeof(int));

    for (int i = 0; i < m; i++) {
        result[i] = (int*)malloc(n * sizeof(int));
        (*returnColumnSizes)[i] = n;
    }

    for (int i = 0; i < originalSize; i++) {
        int row = i / n;
        int col = i % n;
        result[row][col] = original[i];
    }

    return result;
}