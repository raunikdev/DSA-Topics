public class FindingNode {
    public static int Find(Node head,int value){
        Node temp = head;
        while(temp != null){
            if(temp.data == value){
                return 1;
            }
            temp = temp.next;
        }
        return 0;
    }
}
public static void main(String[] args){
    int[] arr = {1,2,3,45,6,7};
    Node head = ConvertingArraytoLL.ConvertingArraytoLL(arr);
    int ans = FindingNode.Find(head,4);
    if(ans ==1){
        System.out.println("Node was Present");
    }else{
        System.out.println("Node was Absent");
    }
}
