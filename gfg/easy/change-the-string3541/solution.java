class Solution {
  String modify(String s) {
    if ( (int)s.charAt(0) <= 90) {
      return s.toUpperCase();
    }
    return s.toLowerCase();
  }
}