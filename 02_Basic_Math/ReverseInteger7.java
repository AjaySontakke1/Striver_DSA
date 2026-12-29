public class ReverseInteger7 {
  int reverse(int x) {
      int rev = 0;
      int sign = 1;

      if (x < 0) {
          sign = -1;
          x = -x;
      }

      while (x > 0) {
          int rem = x % 10;

          if (rev > (Integer.MAX_VALUE - rem) / 10) {
              return 0;
          }

          rev = (rev * 10) + rem;
          x = x / 10;
      }

      return rev * sign;
  }

  public static void main(String[] args) {
      ReverseInteger7 r = new ReverseInteger7();
      System.out.println(r.reverse(1534236469));
  }
}