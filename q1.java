import java.util.Scanner;

class SimpleQueue {
    int[] arr;
    int rear;
    int capacity;

    SimpleQueue(int n) {
        capacity = n;
        arr = new int[n];
        rear = -1;
    }

    boolean isEmpty() {
        return rear == -1;
    }

    boolean isFull() {
        return rear == capacity - 1;
    }

    void enqueue(int x) {
        if (isFull()) {
            System.out.println("Queue Full");
            return;
        }
        arr[++rear] = x;
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Empty");
            return -1;
        }
        int val = arr[0];
        
        for (int i = 0; i < rear; i++) {
            arr[i] = arr[i + 1];
        }
        rear--;
        return val;
    }

    int peek() {
        if (isEmpty()) return -1;
        return arr[0];
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue Empty");
            return;
        }
        for (int i = 0; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleQueue q = new SimpleQueue(5);

        while (true) {
            System.out.println("1-Enqueue 2-Dequeue 3-Peek 4-Display 5-Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Value: ");
                q.enqueue(sc.nextInt());
            } else if (ch == 2) {
                System.out.println("Dequeued: " + q.dequeue());
            } else if (ch == 3) {
                System.out.println("Peek: " + q.peek());
            } else if (ch == 4) {
                q.display();
            } else break;
        }
        sc.close();
    }
}
