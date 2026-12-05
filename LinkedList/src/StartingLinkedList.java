//This is a basic Linked List shown
class Node{
    int data;
    Node next;
    Node(int data,Node next){
        this.data = data;
        this.next = next;
    }
    Node(int data){
        this.data = data;
        this.next = null;
    }

}
public class StartingLinkedList {
    public static void main(String[] args) {
        Node y = new Node(3);
        Node x = new Node(1,y);
        System.out.println(x.next.data); //printed y
    }
}
