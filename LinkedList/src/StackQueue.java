import java.util.LinkedList;

public class StackQueue {
    public static void main(String[] args){
        LinkedList<String> linkedList = new LinkedList<>();

        //Act as Stack
//        linkedList.push("A");
//        linkedList.push("B");
//        linkedList.push("C");
//        linkedList.push("D");
//        linkedList.push("E");
//
//        linkedList.pop();

        //Act as Queue
        linkedList.offer("A");
        linkedList.offer("B");
        linkedList.offer("C");
        linkedList.offer("D");
        linkedList.offer("E");

//        linkedList.poll();

        //Adding letter Z in linked list
        linkedList.add(4,"Z");

        //Removing letter D in linked List
        linkedList.remove("D");

        System.out.println(linkedList.indexOf("B"));

        System.out.println(linkedList);
    }
}