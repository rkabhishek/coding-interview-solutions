// Reverse Integer (Math, Easy)
// https://firecode.io/problems/java/reverse-integer?ref=gh
// Solved 2026-12-03

public class Solution {
  public int reverse(int input) {

    int result = 0;

    while (input > 0) {
      int rem = input % 10;
      result = result * 10 + rem;
      input = input / 10;
    }

    return result;
  }
}
