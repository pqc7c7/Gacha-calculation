package Queue;

public class Queue<I> {

    private int max;
    private int front;// index of first element
    private int rear;// (index of last element) + 1
    I[] arr;

    public Queue(int max) {
        this.max = max;
        arr = (I[])new Object[max];
        front = 0;
        rear = 0;
    }

    public boolean isFull() {
        return (rear+1)%max==front;
    }

    public boolean isEmpty() {
        return front == rear;
    }

    public void addQueue(I x) {
        if(isFull()) {
            throw new RuntimeException("The queue is already full");
        }
        arr[rear] = x;
        rear = (rear+1)%max;
    }

    public I getItem() {
        if(isEmpty()) {
            throw new RuntimeException("The queue is empty");
        }
        I item = arr[front];
        front = (front+1)%max;
        return item;
    }

    public void showHead() {
        if(isEmpty()) {
            throw new RuntimeException("The queue is empty");
        }
        System.out.println(arr[front]);
    }

    public void show() {
        if(isEmpty()){
            throw new RuntimeException("The queue is empty");
        }
        for (int i = 0; i < count(); i++) {
            System.out.println("arr[" + (front+i)%max + "]: " + arr[(front+i)%max]);
        }
    }

    public int count() {
        if(isEmpty()){
            return 0;
        }
        return (rear-front+max)%max;
    }
}
