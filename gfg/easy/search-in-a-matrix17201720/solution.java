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