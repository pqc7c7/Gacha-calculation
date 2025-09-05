package Queue;

import java.util.Objects;
import java.util.Scanner;

public class TestQueue {
    public static void main(String[] args) {
        Queue queue = new Queue(4);
        Scanner scanner = new Scanner(System.in);
        char key = ' ';
        boolean loop = true;
        while (loop){
            System.out.println("s(show)");
            System.out.println("e(exit)");
            System.out.println("a(add)");
            System.out.println("g(get)");
            System.out.println("h(head)");
            System.out.println("please enter:");
            key = scanner.next().charAt(0);

            switch (key) {
                case 's':
                    try {
                        queue.show();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 'e':
                    return;
                case 'a':
                    System.out.println("Enter the number you want to add:");
                    int num = scanner.nextInt();
                    try {
                        queue.addQueue(num);
                    }catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 'g':
                    try {
                        Object item = queue.getItem();
                        System.out.println("Number " + item + " has been gotten");
                    }catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 'h':
                    queue.showHead();
                    break;
                default:
                    break;
            }
        }
    }
}
