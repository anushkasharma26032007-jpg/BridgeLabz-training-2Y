import java.util.Stack;
import java.util.Scanner;

public class Main {
    static Stack<Integer> input = new Stack<>();
    static Stack<Integer> output = new Stack<>();

    static void enqueue(int value) {
        input.push(value);
    }

    static int dequeue() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        if (output.isEmpty()) {
            return -1;
        }
        return output.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            enqueue(sc.nextInt());
        }

        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            System.out.println(dequeue());
        }
        sc.close();
    }
}
