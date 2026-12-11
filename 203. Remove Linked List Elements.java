//203. Remove Linked List Elements
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode inicio = new ListNode(0, head);
        ListNode  actual = inicio;
        
        while ( actual.next != null){
            if(actual.next.val == val){
                actual.next = actual.next.next;
                

            }else{
                actual = actual.next;
            }
        }
        return inicio.next;
    }
}
