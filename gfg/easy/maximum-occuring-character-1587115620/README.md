# Most Frequent Character

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** of lowercase English letters, find the character that occurs the most. If more than one character has the maximum frequency, return the lexicographically smallest one.

 **Examples:** 

```
Input: s = "testsample"
Output: 'e'
Explanation: 'e' is the character which is having the highest frequency.
``` ```
Input: s = "output"
Output: 't'
Explanation: 't' and 'u' are the characters with the same frequency, but 't' is lexicographically smaller.
```

## Solution

**Language:** Java  
**Runtime:** 0.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T07:06:25.524Z  

```java
class Solution {
  public char maxOccurringChar(String s) {
    // code here
    int n = s.length();
    int maxFreq = -1;
    char ans = s.charAt(0);
    char[] arr = s.toCharArray();
    Arrays.sort(arr);
    int i = 0, j = 0;
    while (j < n) {
      if (arr[i] == arr[j])
        j++;
      else {
        int freq = j - i;
        if (freq > maxFreq) {
          maxFreq = freq;
          ans = arr[i];
        }
        i = j;
      }
    }
    int freq = j - i;
    if (freq > maxFreq) {
      maxFreq = freq;
      ans = arr[i];
    }
    return ans;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-occuring-character-1587115620/1)