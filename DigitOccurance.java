import java.util.Scanner;

public class DigitOccurance {
  int count = 0;

  int Count(int[] nums, int Digit) {
    for (int i = 0; i < nums.length; i++) {
      int n = nums[i];
      while (n > 0) {
        int rem = n % 10;
        n = n / 10;
        if (rem == Digit) {
          count += 1;
        }
      }

    }
    return count;
  }

  public static void main(String[] args) {
    int[] num = { 10, 11, 13, 14, 111 };
    DigitOccurance dc = new DigitOccurance();

    System.out.println(dc.Count(num, 1));

  }

}
