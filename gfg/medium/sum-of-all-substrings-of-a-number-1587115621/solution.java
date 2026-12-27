class Solution {
  public static int sumSubstrings(String s) {
    int output = 0;
    for (int i = 0; i < s.length(); i++) {
      for (int j = i; j < s.length(); j++) {
        String ss = s.substring(i, j + 1);
        output += Integer.parseInt(ss);
      }
    }
    return output;
  }
}