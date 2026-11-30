// Recursive Power (Recursion, Easy)
// https://firecode.io/problems/java/recursive-power?ref=gh
// Solved 2026-11-30

public class Solution {

  public long simplePow(int base, int exponent) {
    if (exponent == 0) {
      return 1;
    }

    return base * simplePow(base, exponent - 1);
  }
}
