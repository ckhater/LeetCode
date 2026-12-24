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


import java.math.BigInteger;

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        StringBuilder num1 = new StringBuilder(""),num2 = new StringBuilder("");
        char c ;
        ListNode c1= l1,c2 = l2;
        ListNode tlist = new ListNode(0), tHead;
        while(c1 != null || c2 != null){
            if(c1 != null){
                c = (char) (c1.val + '0');
                num1.insert(0,c);
                c1 = c1.next;
            }
            if(c2 != null){
                c = (char)(c2.val + '0');
                num2.insert(0,c);
                c2 = c2.next;
            }
        }
        BigInteger n1 = new BigInteger(num1.toString());
        BigInteger ntotal = n1.add(new BigInteger(num2.toString()));
        StringBuilder total = new StringBuilder(ntotal.toString());
        int size = total.length();
        tHead = tlist;
        for(int i = size -1;i >= 0;i--){
            tlist.val = (int)(total.charAt(i) - '0');
            if(i != 0){
            tlist.next = new ListNode();
            tlist = tlist.next;
            }
        }
        return tHead;
    }
        
    }