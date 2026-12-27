error id: file:///C:/LeetCode/DigitOccurance.java:java/lang/System#
file:///C:/LeetCode/DigitOccurance.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 413
uri: file:///C:/LeetCode/DigitOccurance.java
text:
```scala
import java.util.Scanner;

public class DigitOccurance {
  int Count(int[] nums, int Digit) {
    int count=0;
    for(int i=0;i<=nums.length;i++ ){
     int n=nums[i];
     while(n>0){
      int rem=n%10;
      n=n/10;
      if(rem== Digit){
        count+=1;
      }
     }

    }
    return count;
    }

  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System@@.in);
    int[] num=[10,20,30,40];
    DigitOccurance DC = new DigitOccurance();
    System.out.println("Ocurrance Of Digit: " + DC.Count(num, 1));
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#