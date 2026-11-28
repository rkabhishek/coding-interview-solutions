// First Unique Character in a String (String, Easy)
// https://firecode.io/problems/java/first-unique-character-in-a-string?ref=gh
// Solved 2026-11-28

import java.util.LinkedHashMap;
import java.util.Map;

public class Solution {
  public char firstUniqueChar(String str) {
    Map<Character, Integer> countMap = new HashMap<>();

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
        int charCount = countMap.getOrDefault(ch, 0);
        countMap.put(ch, charCount + 1);
    }

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
        if (countMap.get(ch) == 1) {
            return ch;
        }
    }

    return '\0';
    }
}
