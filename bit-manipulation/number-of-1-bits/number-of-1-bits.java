// Number of 1 Bits (Bit manipulation, Easy)
// https://firecode.io/problems/java/number-of-1-bits?ref=gh
// Solved 2026-12-02

public class Solution {

  public int hammingWeight(int n) {
    int setBitCount = 0;
    while (n > 0) {
        setBitCount += (n & 1);
        n = n >> 1;
    }
    
    return setBitCount;
  }
}
