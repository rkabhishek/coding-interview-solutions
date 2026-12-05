// Valid Anagram (Sorting, Easy)
// https://firecode.io/problems/java/valid-anagram?ref=gh

import java.util.*;

public class Solution {
  public boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) {
        return false;
    }
        
    int n = s.length();

    char[] charCount = new char[26];
    
    for (int i = 0; i < n; i++) {
        char sChar = s.charAt(i);
        char tChar = t.charAt(i);
        charCount[sChar - 'a']++;
        charCount[tChar - 'a']--;
    }
    
    for (int i = 0; i < 26; i++) {
        if (charCount[i] != 0) {
            return false;
        }
    }
    
    return true;

  }
}
