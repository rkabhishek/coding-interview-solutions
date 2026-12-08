// Palindrome String (Two pointers, Easy)
// https://firecode.io/problems/java/palindrome-string?ref=gh

public class Solution {
  public boolean isPalindrome(String str) {
    int left = 0;
    int right = str.length() - 1;
    
    while (left < right) {
        if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
            return false;
        }
        
        left++;
        right --;
    }
    
    return true;
  }
}
