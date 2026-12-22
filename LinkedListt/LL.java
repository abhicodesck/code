package LinkedListt;

public class LL {    
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    Node head;

    void addFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;

    }
    void addLast(int data){
        Node newNode =new Node(data);
        if(head==null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void deleteFirst(){
        if(head==null){
            System.out.println("empty list");
            return;
        }
        head = head.next;
    }
    void printList(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.print("null");
    }
    void deleteLast(){
        if(head==null){
            System.out.println("empty list");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node temp = head;
        while(temp.next.next!=null){
            temp = temp.next;
        }
        temp.next = null;
    }
    void search(int target){
        if(head==null){
            System.out.println("empty ll");
            return;
        }
        Node temp = head;
        while(temp!=null){
            if(temp.data==target){
                System.out.println("element exists");
                return;
            }
            temp = temp.next;
        }
        System.out.println("element don't exists!");
    }
    void addAtPos(int pos,int data){
        if(pos==0){
            addFirst(data);
            return;
        }
        if(pos<0){
            System.out.println("Invalid pos!");
            return;
        }
        if(head==null){
            System.out.println("empty list");
            return;
        }
        
        
        Node temp = head;
        int currPos=0;
        for(int i=0;i<pos-1;i++){
            if(temp==null){
                System.out.println("invalid pos");
                return;
            }
            temp= temp.next;
        }
        if(temp==null){
            System.out.println("Invalid pos!");
            return;
        }
        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
    }
    void deleteAtPos(int pos){
        if(pos<0){
            System.out.println("invalid pos");
            return;
        }
        if(pos==0){
            deleteFirst();
            return;
        }
        Node temp = head;
        for(int i=0;i<pos-1;i++){
            if(temp==null || temp.next==null){
                System.out.println("invalid!");
                return;
            }
            temp = temp.next;
        }
        if(temp.next==null){
            System.out.println("invalid pos@!");
            return;
        }
        Node temp1=temp.next;
        temp.next = temp1.next;
    }
}
