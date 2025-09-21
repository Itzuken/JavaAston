package FirstTask;

public class MyHashMap<K, V> {
    static final int DEFAULT_CAPACITY = 16;
    Node<K,V>[] table;
    int size;

    private static class Node<K, V>{
        final K key;
        V value;
        Node<K,V> next;
        Node(K key, V value, Node<K,V> next){
            this.key = key; this.value = value; this.next = next;
        }
    }
    public MyHashMap(){
        table = new Node[DEFAULT_CAPACITY];
    }
    public V put(K key, V value){
        int index = getIndex(key);
        Node<K,V> current = table[index];
        while (current != null) {
            if (current.key.equals(key)){
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
            current = current.next;
        }
        table[index] = new Node<>(key, value, table[index]);
        size++;
        return null;
    }
    public V get(K key){
        int index = getIndex(key);
        Node<K,V> current = table[index];
        while (current != null){
            if(current.key.equals(key)){
                return current.value;
            }
            current = current.next;
        }
        return null;
    }
    public V remove(K key){
        int index = getIndex(key);
        Node<K,V> current = table[index];
        Node<K,V> prev = null;
        while(current != null){
            if(current.key.equals(key)){
                if(prev == null){
                    table[index] = current.next;
                } else{
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }
    public int getIndex(K key){
        return Math.abs(key.hashCode()) % table.length;
    }
    public static void main(String[] args){
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("one", 5);
        map.put("two", 10);
        map.put("three", 15);
        System.out.println("Получаем two: " + map.get("two"));
        System.out.println("Размер: " + map.size);
        map.put("two", 25);
        System.out.println("Получаем two после обновления: " + map.get("two"));
        Integer removed = map.remove("two");
        System.out.println("Удалено: " + removed);
        System.out.println("Размер после удаления: " + map.size);
    }
}
