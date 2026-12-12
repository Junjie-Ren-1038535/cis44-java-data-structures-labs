import java.util.ArrayList;
import java.util.LinkedList;

// Use the same Entry<K, V> and MapADT<K, V> as in Project 1

// --- 4. Implementation: Separate Chaining Hash map ---
// Time Complexity: get/put/remove are O(1) expected (Amortized)
class SeparateChainingMap<K, V> implements MapADT<K, V> {
    private ArrayList<LinkedList<Entry<K, V>>> table;
    private int size = 0;
    private final int N = 11; // Use a prime number for table capacity

    public SeparateChainingMap() {
        table = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            table.add(new LinkedList<Entry<K, V>>());
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode() % N);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // TODO: Complete this method (O(1) expected time)
    public V get(K key) {
        // 1. Calculate the hash index (bucket).
        int hashedVal = hash(key);
        LinkedList<Entry<K, V>> list = table.get(hashedVal);
        for (int i = 0; i < list.size(); i++) {
            Entry<K, V> e = list.get(i);
            if (e.getKey().equals(key)) {
                return e.getValue();
            }
        }
        return null;
        // 2. Search linearly within the bucket's linked list for the key.

    }

    // 3. If key is not found in the bucket, return null.


    public V put(K key, V value) {
        int h = hash(key);
        LinkedList<Entry<K, V>> bucket = table.get(h);
        // Check if key already exists in the bucket
        for (Entry<K, V> e : bucket) {
            if (e.getKey().equals(key)) {
                V ret = e.getValue();
                e.setValue(value);
                return ret;
            }
        }
        Entry<K, V> e = new Entry<>(key, value);
        bucket.add(0, e);
        size++;
        return null;
        // Key is new: add to the front of the list

    }

    public V remove(K key) {
        int h = hash(key);
        LinkedList<Entry<K, V>> bucket = table.get(h);
        Entry<K, V> toRemove = null;
        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                toRemove = entry;
                break;
            }
        }

        if (toRemove != null) {
            V oldValue = toRemove.getValue();
            bucket.remove(toRemove);
            size--;
            return oldValue;
        }
        return null;
    }
}

public class SeparateChainingMapDriver {
    public static void main() {
        System.out.println("Test SeparateChainingMap");
        SeparateChainingMap<Integer, String> map = new SeparateChainingMap<>();
        map.put(11, "A");
        map.put(22, "B");
        map.put(33, "C");

        if (map.get(11).equals("A") && map.get(22).equals("B") && map.get(33).equals("C")) {
            System.out.println("Passed: map.get(11).equals(A) && map.get(22).equals(B) && map.get(33).equals(C)");
        }
        if (map.put(5, "A") == null) {
            map.put(5, "A");
            System.out.println("Passed: map.put(5,A)");
        }
        if (map.put(7, "B") == null) {
            map.put(7, "B");
            System.out.println("Passed: map.put(7,B)");
        }
        if (map.put(2, "C") == null) {
            map.put(2, "C");
            System.out.println("Passed: map.put(2,C)");
        }
        if (map.put(2, "E").equals("C")) {
            map.put(2, "E");
            System.out.println("Passed: map.put(2,E)");
        }
        if (map.get(7).equals("B")) {
            map.get(7);
            System.out.println("Passed: map.get(7)");
        }
        if (map.remove(5).equals("A")) {
            map.remove(5);
            System.out.println("Passed: map.remove(5)");
        }
    }
}
