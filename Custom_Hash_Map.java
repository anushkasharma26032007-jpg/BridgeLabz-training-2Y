import java.util.LinkedList;
import java.util.Scanner;

class MyHashMap {
    static class Pair {
        int key;
        int value;

        Pair(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int size = 100;
    private LinkedList<Pair>[] buckets;

    @SuppressWarnings("unchecked")
    MyHashMap() {
        buckets = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int getIndex(int key) {
        return Math.floorMod(key, size);
    }

    void put(int key, int value) {
        int index = getIndex(key);

        for (Pair pair : buckets[index]) {
            if (pair.key == key) {
                pair.value = value;
                return;
            }
        }

        buckets[index].add(new Pair(key, value));
    }

    int get(int key) {
        int index = getIndex(key);

        for (Pair pair : buckets[index]) {
            if (pair.key == key) {
                return pair.value;
            }
        }

        return -1;
    }

    void remove(int key) {
        int index = getIndex(key);

        for (int i = 0; i < buckets[index].size(); i++) {
            if (buckets[index].get(i).key == key) {
                buckets[index].remove(i);
                return;
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyHashMap map = new MyHashMap();
        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int operation = sc.nextInt();
            int key = sc.nextInt();

            if (operation == 1) {
                int value = sc.nextInt();
                map.put(key, value);
            } else if (operation == 2) {
                System.out.println(map.get(key));
            } else if (operation == 3) {
                map.remove(key);
            }
        }
        sc.close();
    }
}
