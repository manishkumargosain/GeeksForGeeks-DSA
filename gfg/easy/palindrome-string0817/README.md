# Palindrome String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, find if it is a palindrome. A string is considered a palindrome if it reads the same forwards and backwards.

 **Examples :** 

```
Input: s = "abba"
Output: true
Explanation: "abba" reads the same forwards and backwards, so it is a palindrome.
``` ```
Input: s = "abc" 
Output: false
Explanation: "abc" does not read the same forwards and backwards, so it is not a palindrome.
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T06:37:09.082Z  

```java
class Solution {
  boolean isPalindrome(String s) {
    // code here
    int fi = 0, la = s.length() - 1;

    while (fi < la) {
      if (s.charAt(fi) == s.charAt(la)) {
        fi++;
        la--;
      } 
      else return false;
    }
    return true;
  }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/palindrome-string0817/1)