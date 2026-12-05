public class Traversal {
    public static void Traversal(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

    }
}

void main() {
    int[] arr ={12,3,4,5,6};
    Node head = ConvertingArraytoLL.ConvertingArraytoLL(arr);
    Traversal.Traversal(head);
}
