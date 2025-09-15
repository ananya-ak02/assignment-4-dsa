import java.util.Scanner;

class CircularQueue {
    int[] arr;
    int front, rear, size, capacity;

    CircularQueue(int n) {
        capacity = n;
        arr = new int[n];
        front = 0;
        rear = -1;
        size = 0;
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == capacity;
    }

    void enqueue(int x) {
        if (isFull()) {
            System.out.println("Queue Full");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = x;
        size++;
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Empty");
            return -1;
        }
        int val = arr[front];
        front = (front + 1) % capacity;
        size--;
        return val;
    }

    int peek() {
        if (isEmpty()) return -1;
        return arr[front];
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue Empty");
            return;
        }
        int i = front;
        int counted = 0;
        while (counted < size) {
            System.out.print(arr[i] + " ");
            i = (i + 1) % capacity;
            counted++;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CircularQueue q = new CircularQueue(5);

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

