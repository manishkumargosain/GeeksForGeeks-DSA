# Search in a Row-Column Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2D integer matrix **mat[][]**, where each row and column is sorted in increasing order, and a number **x**, check if the element x is present in the matrix.

 **Examples:** 

```
Input: mat[][] = [[3, 30, 38], [20, 52, 54], [35, 60, 69]], x = 62
Output: false
Explanation: 62 is not present in the matrix, so output is false.

``` ```
Input: mat[][] = [[18, 21, 27], [38, 55, 67]], x = 55
Output: true
Explanation: 55 is present in the matrix.
``` ```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], x = 3
Output: true
Explanation: 3 is present in the matrix.
```

## Solution

**Language:** Java  
**Runtime:** 1.7 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T16:01:51.519Z  

```java
class Solution {
    public boolean matSearch(int arr[][], int tar) {
        // code here
         int m = arr.length , n = arr[0].length;
         int i = 0 , j = n-1;
         while(i<m && j>=0){
             if(arr[i][j]> tar)j--;
             else if(arr[i][j]< tar)i++;
             else return true;
         }
         return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-in-a-matrix17201720/1)