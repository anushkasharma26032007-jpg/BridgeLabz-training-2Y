import java.util.ArrayList;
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

        HashMap<Long, ArrayList<Integer>> map = new HashMap<>();
        map.put(0L, new ArrayList<>());
        map.get(0L).add(-1);

        long sum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            if (map.containsKey(sum)) {
                found = true;
                for (int previous : map.get(sum)) {
                    int start = previous + 1;
                    System.out.println(start + " " + i);
                }
            }

            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }

        if (!found) {
            System.out.println("No zero-sum subarray found");
        }
        sc.close();
    }
}
