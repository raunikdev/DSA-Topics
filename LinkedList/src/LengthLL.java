public class LengthLL {
    public static int Length(Node head){
        Node temp = head;
        int count = 0;
        while(temp != null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
            count++;
        }
        System.out.println();
        return count;
    }
}
public static void main(String[] args){
    int[] arr = {12,3,4,67,9,7};
    Node head = ConvertingArraytoLL.ConvertingArraytoLL(arr);
    System.out.println("Count of Linked List: "+LengthLL.Length(head));
}