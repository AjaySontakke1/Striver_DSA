public class MissingNumber268 {
  int missingNumber(int[] nums) {
    int n = nums.length ;
  
    int NumSum = 0;
    for (int i = 0; i < nums.length; i++) {
      NumSum += nums[i];
    }
    int total = (n * (n + 1)) / 2;
    int missingNumber = total - NumSum;

    return missingNumber;
  }

  public static void main(String[] args) {
    MissingNumber268 ms = new MissingNumber268();
    int[] nums = { 3,0,1 };
    System.out.println(ms.missingNumber(nums));
  }
}
