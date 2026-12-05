// Palindrome Number (Math, Easy)
// https://firecode.io/problems/java/palindrome-number?ref=gh

public class Solution {
  public Boolean isPalindrome(int input) {
    int temp = input;

    int reverse = 0;

    while (temp > 0) {
      int rem = temp % 10;
      reverse = reverse * 10 + rem;
      temp = temp / 10;
    }

    return reverse == input;
  }
}
