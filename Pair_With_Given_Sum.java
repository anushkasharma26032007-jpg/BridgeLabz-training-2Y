import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        HashMap<Integer, Integer> map = new HashMap<>();
        boolean found = false;

        for (int value : arr) {
            int needed = target - value;

            if (map.containsKey(needed)) {
                System.out.println(needed + " " + value);
                found = true;
                break;
            }

            map.put(value, 1);
        }

        if (!found) {
            System.out.println("No pair found");
        }
        sc.close();
    }
}
