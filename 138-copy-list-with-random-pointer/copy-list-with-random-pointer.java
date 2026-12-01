/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
   public Node copyRandomList(Node head) {
        Node tempA = head;
        Node tempB = DeepCopy(head);
        Node a =tempA;
        Node b = tempB;
        HashMap<Node, Node> map = new HashMap<>();
        map.put(null,null);
        while(a!=null){
            map.put(a,b);
            a = a.next;
            b = b.next;
        }
        a = tempA;
        while(a!=null){
            map.get(a).random = map.get(a.random);
            a = a.next;
        }
        return tempB;
        
    }
    public Node DeepCopy(Node head) {
        Node dummy = new Node(0);
        Node temp2 = dummy;
        Node temp = head;
        while (temp != null) {
            temp2.next = new Node(temp.val);
            temp2 = temp2.next;
            temp = temp.next;
        }
        return dummy.next;
    }
}