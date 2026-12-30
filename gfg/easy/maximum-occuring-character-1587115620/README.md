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
**Submitted:** 2026-12-30T08:58:36.628Z  

```java
class Solution {
  public char maxOccurringChar(String s) {
    // code here
    int n = s.length();
    int [] freqArr = new int[26];
    for (int i = 0; i < n ; i++) {
        char ch = s.charAt(i);
        int idx = ch-97;
        freqArr[idx]++;
    }
    int maxFreq = 0;
    char ans = s.charAt(0);
    for (int i = 0; i < 26; i++) {
        if(freqArr[i]>maxFreq){
            maxFreq=freqArr[i];
            ans = (char)(i+97);
        }
    }
    
    return ans;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-occuring-character-1587115620/1)