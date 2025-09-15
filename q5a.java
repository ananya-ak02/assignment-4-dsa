import java.util.Scanner;

class StackUsingTwoArrayQueues {
    static class ArrayQueue {
        int[] arr;
        int rear;
        int capacity;

        ArrayQueue(int n) {
            capacity = n;
            arr = new int[n];
            rear = -1;
        }

        boolean isEmpty() {
            return rear == -1;
        }

        void enqueue(int x) {
            if (rear < capacity - 1) arr[++rear] = x;
        }

        int dequeue() {
            if (isEmpty()) return -1;
            int val = arr[0];
            for (int i = 0; i < rear; i++) arr[i] = arr[i + 1];
            rear--;
            return val;
        }

        int size() {
            return rear + 1;
        }

        int peek() {
            if (isEmpty()) return -1;
            return arr[0];
        }
    }

    ArrayQueue q1 = new ArrayQueue(100);
    ArrayQueue q2 = new ArrayQueue(100);

    void push(int x) {
        q2.enqueue(x);
        while (!q1.isEmpty()) q2.enqueue(q1.dequeue());
        // swap q1 and q2 contents
        ArrayQueue tmp = q1;
        q1 = q2;
        q2 = tmp;
    }

    int pop() {
        return q1.dequeue();
    }

    int top() {
        return q1.peek();
    }

    boolean empty() {
        return q1.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackUsingTwoArrayQueues s = new StackUsingTwoArrayQueues();

        while (true) {
            System.out.println("1-Push 2-Pop 3-Top 4-Exit");
            int ch = sc.nextInt();
            if (ch == 1) s.push(sc.nextInt());
            else if (ch == 2) System.out.println(s.pop());
            else if (ch == 3) System.out.println(s.top());
            else break;
        }
        sc.close();
    }
}

