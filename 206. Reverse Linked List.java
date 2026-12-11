//206. Reverse Linked List
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode anterior = null ;
        ListNode actual = head;
        ListNode siguiente;
      while(actual != null){
        siguiente = actual.next;
        actual.next = anterior;
        anterior = actual;
        actual = siguiente;
      }  
      return anterior;
    }
}
