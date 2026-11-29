import java.util.LinkedList;

public class Main{
    public static void main(String[] args){
        LinkedList<String> linkedList = new LinkedList<>();

        //Act as Stack
        linkedList.push("A");
        linkedList.push("B");
        linkedList.push("C");
        linkedList.push("D");
        linkedList.push("E");

        linkedList.pop();

        //Act as Queue
        linkedList.offer("A");
        linkedList.offer("B");
        linkedList.offer("C");
        linkedList.offer("D");
        linkedList.offer("E");

        linkedList.poll();

        System.out.println(linkedList);
    }
}