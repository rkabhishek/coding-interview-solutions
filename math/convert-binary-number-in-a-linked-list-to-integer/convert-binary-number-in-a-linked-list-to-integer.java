// Convert Binary Number in a Linked List to Integer (Math, Easy)
// https://firecode.io/problems/java/convert-binary-number-in-a-linked-list-to-integer?ref=gh
// Solved 2026-12-04

public class Solution {

  public int getDecimalValue(ListNode head) {
    int length = 0;
    ListNode temp = head;
    while (temp != null) {
      length++;
      temp = temp.next;
    }

    int value = 0;
    int position = length - 1;
    while (head != null) {
      value = value + ((int) Math.pow(2, position) * head.data);
      position--;
      head = head.next;
    }

    return value;

  }
}
