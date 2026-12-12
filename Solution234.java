/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
import java.util.ArrayList;

class Solution234 {
    public boolean isPalindrome(ListNode head) {

    ArrayList<Integer> valores=new ArrayList<>();
    ListNode actual= head;

    while (actual !=null){
        valores.add(actual.val);
        actual=actual.next;
    }
    
    int izquierda=0;
    int derecha=valores.size()-1;
    
    while (izquierda<derecha){
    if (!valores.get(izquierda).equals(valores.get(derecha))){
        return false;
    } 
    izquierda ++;
    derecha -- ;   
    }
    return true;
}
}