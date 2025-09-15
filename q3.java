import java.util.Scanner;

class InterleaveQueueArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();                
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        if (n % 2 != 0) {
            System.out.println("Need even number of elements");
            sc.close();
            return;
        }

        int half = n / 2;
        int[] res = new int[n];

        for (int i = 0; i < half; i++) {
            res[2 * i] = a[i];
            res[2 * i + 1] = a[i + half];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(res[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}

