// Longest Palindrome (Greedy, Easy)
// https://firecode.io/problems/java/longest-palindrome?ref=gh

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public int longestPalindrome(String s) {
    int[] freq = new int[52];
    for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);
        if (ch >= 'a' && ch <= 'z') {
            freq[ch - 'a']++;
        } else if (ch >= 'A' && ch <= 'Z') {
            freq[ch - 'A' + 26]++;
        }
    }

    int longestPalLength = 0;
    boolean foundOne = false;

    for (int i = 0; i < 52; i++) {
        int val = freq[i];
        if (val > 1) {
            if (val % 2 == 0) {
                longestPalLength += val;
            } else {
                longestPalLength += val - 1;
                foundOne = true;
            }
        } else if (val == 1) {
            foundOne = true;
        }
    }
    
    return longestPalLength + (foundOne ? 1 : 0);
  }
}
