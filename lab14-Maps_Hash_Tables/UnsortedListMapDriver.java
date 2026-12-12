import java.util.ArrayList;

// --- 1. Entry ADT ---
class Entry<K, V> {
    private final K key;
    private V value;

    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
    }
    public K getKey() { return key; }
    public V getValue() { return value; }
    public V setValue(V value) {
        V old = this.value;
        this.value = value;
        return old;
    }
}

// --- 2. Common Map Interface ---
interface MapADT<K, V> {
    V get(K key);
    V put(K key, V value);
    V remove(K key);
    int size();
    boolean isEmpty();
}

// --- 3. Implementation: Unsorted List Map ---
class UnsortedListMap<K, V> implements MapADT<K, V> {
    private ArrayList<Entry<K, V>> list = new ArrayList<>();
    private int findEntryIndex(K key) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getKey().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public int size() { return list.size(); }
    public boolean isEmpty() { return list.isEmpty(); }

    public V get(K key) {
        int i = findEntryIndex(key);
        return (i != -1) ? list.get(i).getValue() : null;
    }

    public V remove(K key) {
        int i = findEntryIndex(key);
        if (i != -1) {
            V oldValue = list.get(i).getValue();
            list.remove(i);
            return oldValue;
        }
        return null;
    }

    // TODO: Complete this method (O(n))
    public V put(K key, V value) {
        // 1. Search for existing key.
        int index = findEntryIndex(key);
        if(index != -1){
            Entry<K, V> e = list.remove(index);
            V val = e.getValue();
            e.setValue(value);
            list.add(e);
            return val;
        }else{
            Entry<K, V> e = new Entry<>(key, value);
            list.add(e);
            return null;
        }

        // 2. If found, update the value and return the old value.


        // 3. If not found, add a new entry and return null.

    }
}
public class UnsortedListMapDriver{
    public static void main(){
        /*put(5, A) (Output: null)

        put(7, B) (Output: null)

        put(2, C) (Output: null)

        put(2, E) (Output: C - demonstrates value replacement)

        get(7) (Output: B)

        remove(5) (Output: A)*/
        UnsortedListMap<Integer, Character> Map = new UnsortedListMap<>();
        System.out.println("-- Testing UnsortedListMap --");
        if(Map.put(5, 'A') == null){
            Map.put(5, 'A');
            System.out.println("Passed: Map.put(5,'A')");
        }
        if(Map.put(7, 'B') == null){
            Map.put(7, 'B');
            System.out.println("Passed: Map.put(7,'B')");
        }
        if(Map.put(2, 'C') == null){
            Map.put(2, 'C');
            System.out.println("Passed: Map.put(2,'C')");
        }
        if(Map.put(2, 'E') == 'C'){
            Map.put(2, 'E');
            System.out.println("Passed: Map.put(2,'E')");
        }
        if(Map.get(7) == 'B'){
            Map.get(7);
            System.out.println("Passed: Map.get(7)");
        }
        if(Map.remove(5) == 'A'){
            Map.remove(5);
            System.out.println("Passed: Map.remove(5)");
        }
    }
}
