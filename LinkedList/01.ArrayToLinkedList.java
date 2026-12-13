/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node (int d) {
       data = d;
       next = null;
    }
};
*/
class Solution {
    public Node arrayToList(int arr[]) {
        Node head=null;
        int n = arr.length;
        if(n==0 || arr == null)return head;
        for(int i=n-1;i>=0;i--)
        {
            Node temp = new Node(arr[i]);
            temp.next = head;
            head = temp;
        }
        return head;
    }
}
