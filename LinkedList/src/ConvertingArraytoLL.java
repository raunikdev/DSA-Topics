class Node1{
    int data;
    Node next;
    Node1(int data){
        this.data = data;
        this.next = null;
    }
    Node1(int data,Node next){
        this.data = data;
        this.next = next;
    }
}
public static Node ConvertingArraytoLL(){
        int[] arr = {1,2,3,4,5};
        for(int i=0;i<arr.length;i++){
            int data = arr[i];
            Node temp = new Node(arr[i+1]);
            Node node = new Node(data,temp);

        }
}

void main() {

}


