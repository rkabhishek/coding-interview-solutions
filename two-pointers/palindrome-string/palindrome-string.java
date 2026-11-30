// Palindrome String (Two pointers, Easy)
// https://firecode.io/problems/java/palindrome-string?ref=gh
// Solved 2026-12-01

public class Solution {
  public boolean isPalindrome(String str) {
    for (int i = 0; i < str.length() / 2; i++) {
      char left = Character.toLowerCase(str.charAt(i));
      char right = Character.toLowerCase(str.charAt(str.length() - 1 - i));
      
      if (left != right) {
          return false;
      }
    }

    return true;
  }
}
