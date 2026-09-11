package LinkedListt;
class Node{
    String data;
    Node next;

Node(String data) {
    this.data = data;
    this.next = null;
    }
   
}

public class cwh_ll{
    Node head;
    public void addFirst(String data){
    Node newNode = new Node(data);
    if(head==null){
        head = newNode;
        return;
    }
    newNode.next = head;
    head = newNode;
}
    public void printList() {
    Node curr = head;

    while (curr != null) {
        System.out.print(curr.data + " -> ");
        curr = curr.next;
    }

    System.out.println("null");
}
    public static void main(String[] args) {
        cwh_ll n = new cwh_ll();
        n.addFirst("is");
        n.printList();
    }
}