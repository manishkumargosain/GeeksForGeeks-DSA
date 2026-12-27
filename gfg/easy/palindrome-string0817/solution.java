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