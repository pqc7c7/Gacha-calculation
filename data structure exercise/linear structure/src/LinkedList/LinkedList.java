package LinkedList;

public class LinkedList {

    int numberOfElement;
    LinkedListNode head;

    public LinkedList() {
        numberOfElement = 0;
    }
    public boolean isEmpty() {
        return numberOfElement == 0;
    }
    public void insert(LinkedListNode item) {
        if(isEmpty()){
            head = item;
            numberOfElement++;
            return;
        }

        LinkedListNode cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = item;
        numberOfElement++;
    }

    public void show() {
        if(isEmpty()){
            throw new RuntimeException("the list is empty");
        }
        LinkedListNode cur = head;
        while (true) {
            System.out.println(cur.toString());
            if(cur.next == null){
                break;
            }
            cur = cur.next;
        }
    }

    public static void main(String[] args) {
        LinkedListNode song = new LinkedListNode(1, "宋江");
        LinkedListNode lu = new LinkedListNode(2, "卢俊义");
        LinkedListNode wu = new LinkedListNode(3, "吴用");
        LinkedList linkedList = new LinkedList();
        linkedList.insert(song);
        linkedList.insert(lu);
        linkedList.insert(wu);

        linkedList.show();
    }
}
