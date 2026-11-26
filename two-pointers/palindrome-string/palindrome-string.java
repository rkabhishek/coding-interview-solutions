// Palindrome String (Two pointers, Easy)
// https://firecode.io/problems/java/palindrome-string?ref=gh
// Solved 2026-11-26

public class Solution {
  public boolean isPalindrome(String str) {
    int len = str.length();
    for (int i = 0; i < len / 2; i++) {
        char front = Character.toLowerCase(str.charAt(i));
        char back = Character.toLowerCase(str.charAt(len - 1 - i));
        if (front != back) {
            return false;
        }
    }

    return true;
  }
}
