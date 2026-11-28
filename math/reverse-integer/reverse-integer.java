// Reverse Integer (Math, Easy)
// https://firecode.io/problems/java/reverse-integer?ref=gh
// Solved 2026-11-28

public class Solution {
  public int reverse(int input) {
    int reverse = 0;
    int rem = 0;

    while (input > 0) {
      rem = input % 10;
      reverse = reverse * 10 + rem;
      input = input / 10;
    }

    return reverse;
  }
}
