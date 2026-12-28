// class Solution {
//   public int countOdds(int low, int high) {
//       int total = high - low + 1;
//       if (low % 2 != 0 && high % 2 != 0) {
//           return total / 2 + 1;
//       }
//       return total / 2;
//   }
// }

public class CountOddNumber1523 {
  int countOdds(int low, int high) {
    int count = 0;
    for (int i = low; i <= high; i++) {
      if (i % 2 != 0) {
        count += 1;
      }
    }
    return count;
  }

  public static void main(String[] args) {
    CountOddNumber1523 CD = new CountOddNumber1523();

    System.out.println(CD.countOdds(8, 10));
  }
}
