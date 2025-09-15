import java.util.Scanner;

class FirstNonRepeatingArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int[] freq = new int[256];
        char[] queue = new char[s.length()];
        int front = 0, rear = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch]++;

            // push to queue
            queue[++rear] = ch;

            // pop from front while repeated
            while (front <= rear && freq[queue[front]] > 1) {
                front++;
            }

            if (front > rear) System.out.print("-1 ");
            else System.out.print(queue[front] + " ");
        }
        System.out.println();
        sc.close();
    }
}

