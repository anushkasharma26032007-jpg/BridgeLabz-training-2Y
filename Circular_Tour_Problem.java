import java.util.Scanner;

public class Main {
    static int findStart(int[] petrol, int[] distance) {
        int total = 0;
        int current = 0;
        int start = 0;

        for (int i = 0; i < petrol.length; i++) {
            int difference = petrol[i] - distance[i];
            total += difference;
            current += difference;

            if (current < 0) {
                start = i + 1;
                current = 0;
            }
        }

        if (total < 0) {
            return -1;
        }
        return start;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] distance = new int[n];

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }

        System.out.println(findStart(petrol, distance));
        sc.close();
    }
}
