// Excel Sheet Column Number (Math, Easy)
// https://firecode.io/problems/java/excel-sheet-column-number?ref=gh

public class Solution {

  public int titleToNumber(String columnTitle) {
    int len = columnTitle.length();
    int ans = 0;

    for (int i = 0; i < len; i++) {
        char ch = columnTitle.charAt(i);
        int value = ch - 'A' + 1;

        ans = ans + (value * (int)Math.pow(26, len - i - 1));
    }
    
    return ans;

  }
}
