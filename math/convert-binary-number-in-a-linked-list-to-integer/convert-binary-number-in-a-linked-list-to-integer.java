// Convert Binary Number in a Linked List to Integer (Math, Easy)
// https://firecode.io/problems/java/convert-binary-number-in-a-linked-list-to-integer?ref=gh

public class Solution {

  public int getDecimalValue(ListNode head) {
    int count = 0;
    ListNode ptr = head;

    while (ptr != null) {
      count++;
      ptr = ptr.next;
    }

    
    int sum = 0;
    while (head != null) {
      sum = sum + (head.data * (int)Math.pow(2, count - 1));
      count --;
      head = head.next;
    }

    return sum;
  }
}
