public class DifferenceOfSum2535 {
  int differenceOfSum(int[] nums) {
    int Digitsum = 0;
    int NumSum = 0;
    for (int i = 0; i < nums.length; i++) {
      Digitsum += nums[i];
    }
    for (int i = 0; i < nums.length; i++) {
      int n = nums[i];
      while (n > 0) {
        int rem = n % 10;
        n = n / 10;
        NumSum += rem;

      }
    }
    int Diff = Digitsum - NumSum;
    return Diff;

  }

  public static void main(String[] args) {
    int[] num = new int[] { 1, 15, 6, 3 };
    DifferenceOfSum2535 DF = new DifferenceOfSum2535();
    System.out.println(DF.differenceOfSum(num));
  }
}
