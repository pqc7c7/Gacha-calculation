package LinkedList;

public class LinkedListNode {
    int num;
    String name;
    LinkedListNode next;

    public LinkedListNode(int num, String name) {
        this.num = num;
        this.name = name;
    }


    @Override
    public String toString() {
        return "num=" + num +
                ", name='" + name + '\'';
    }
}
