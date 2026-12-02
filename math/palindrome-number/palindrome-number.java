// Palindrome Number (Math, Easy)
// https://firecode.io/problems/java/palindrome-number?ref=gh
// Solved 2026-12-03

public class Solution {
  public Boolean isPalindrome(int input) {
    int reverse = 0;

    int temp = input;
    while (temp > 0) {
      int rem = temp % 10;
      reverse = reverse * 10 + rem;
      temp = temp / 10;
    }

    return reverse == input;
  }
}
