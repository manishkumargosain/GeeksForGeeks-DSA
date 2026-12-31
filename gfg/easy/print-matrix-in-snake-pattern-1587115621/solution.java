class Solution {
  static ArrayList<Integer> snakePattern(int arr[][]) {
    // code here
    ArrayList<Integer> arrayList = new ArrayList<>();
    for (int i = 0; i < arr.length; i++) {
      if (i % 2 == 0) {
        for (int j = 0; j < arr[0].length; j++) {
          arrayList.add(arr[i][j]);
        }
      } else {
        for (int j = arr[0].length - 1; j >= 0; j--) {
          arrayList.add(arr[i][j]);
        }
      }
    }
    return arrayList;
  }
}