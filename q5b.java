import java.util.Scanner;

class StackUsingOneArrayQueue {
    static class ArrayQueue {
        int[] arr;
        int rear;

        ArrayQueue(int n) {
            arr = new int[n];
            rear = -1;
        }

        boolean isEmpty() {
            return rear == -1;
        }

        void enqueue(int x) {
            arr[++rear] = x;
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

    ArrayQueue q = new ArrayQueue(100);

    void push(int x) {
        q.enqueue(x);
        int n = q.size();
        for (int i = 0; i < n - 1; i++) {
            q.enqueue(q.dequeue());
        }
    }

    int pop() {
        return q.dequeue();
    }

    int top() {
        return q.peek();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackUsingOneArrayQueue s = new StackUsingOneArrayQueue();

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
