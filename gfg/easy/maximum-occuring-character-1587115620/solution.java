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