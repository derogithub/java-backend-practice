package day2;

import java.util.Objects;

/**
 * 题 1：手写一个简化版 HashMap（核心题）
 * 实现一个最简单的 HashMap：
 * <p>
 * public class MyHashMap<K, V> {
 * <p>
 * public void put(K key, V value) { }
 * <p>
 * public V get(K key) { }
 * }
 * 要求：
 * <p>
 * 使用数组 + 链表
 * 初始容量 16
 * 使用 hash & (n - 1) 定位 index
 * 支持 key 冲突
 * 不需要实现 resize（第一版）
 * ⚠ 不允许直接使用 java.util.HashMap
 * <p>
 * <p>
 * 进阶 1：
 * 给 MyHashMap 加上：
 * <p>
 * size()
 * remove()
 * <p>
 * 进阶 2：
 * 实现 resize：
 * <p>
 * 当 size > capacity * 0.75
 * 扩容为原来的 2 倍
 * 重新计算 index
 * 面试重点：
 * <p>
 * 为什么容量必须是 2 的幂？
 * 为什么扩容必须重新计算 index？
 */
class Subject1 {
    public static void main(String[] args) {
        System.out.println("Subject1");

        MyHashMap<String, String> map = new MyHashMap<String, String>();
        map.put("zhangsan", "iphone");
        map.put("lisi", "sansung");
        map.put("wangwu", "xiaomi");
        System.out.println(map.get("zhangsan"));

        map.remove("wangwu");
        System.out.println(map.get("wangwu"));

        map.put("wangwu", "xiaomi");
        map.put("zhaoliu", "vivo");
        map.put("a", "aa");
        map.put("b", "bb");
        map.put("c", "cc");
        map.put("d", "dd");
        map.put("e", "ee");
        map.put("f", "ff");
        map.put("g", "gg");
        map.put("h", "hh");
        map.put("i", "ii");
        map.put("j", "jj");
        map.put("k", "kk");
        map.put("l", "ll");
        map.put("m", "mm");
        map.put("n", "nn");
    }
}

class MyHashMap<K, V> {
    //默认容量
    private static final int DEFAULT_CAPACITY = 16;
    //存数据的数组
    Node<K, V>[] table;
    //大小
    private int size;
    //装载因子
    private static final double LOAD_FACTOR = 0.75;

    public MyHashMap() {
        this.table = new Node[DEFAULT_CAPACITY];
    }

    public void put(K key, V value) {

        //计算index
        int index = getIndex(key);

        //查是否存在
        Node<K, V> node = table[index];
        if (node == null) {
            //不存在，直接放
            table[index] = new Node<>(key, value, null);
            size++;
            //扩容
            if (size > table.length * LOAD_FACTOR) {
                resize();
            }
            return;
        } else {
            //存在

            //遍历链表
            Node<K, V> current = node;
            while (current != null) {
                //index相同，就覆盖
                if (Objects.equals(key, current.key)) {
                    current.value = value;
                    return;
                }

                current = current.next;
            }

            //没有相同，放入
            table[index] = new Node<>(key, value, node);
            size++;
            //扩容
            if (size > table.length * LOAD_FACTOR) {
                resize();
            }
        }

    }

    public V get(K key) {
        //算index
        int index = getIndex(key);

        Node<K, V> node = table[index];
        //遍历
        while (node != null) {
            if (Objects.equals(key, node.key)) {
                return node.value;
            }

            node = node.next;
        }

        //不存在
        return null;
    }

    private int getIndex(K key) {
        int hash;
        if (key == null) {
            hash = 0;
        } else {
            hash = key.hashCode();
        }

        return hash & (table.length - 1);
    }

    public int size() {
        return size;
    }

    public V remove(K key) {
        int index = getIndex(key);

        Node<K, V> current = table[index];
        Node<K, V> pre = null;

        while (current != null) {
            if (Objects.equals(key, current.key)) {
                //放到合适的位置
                if (pre == null) {
                    table[index] = current.next;
                } else {
                    pre.next = current.next;
                }

                size--;
                return current.value;
            }

            //下一个
            pre = current;
            current = current.next;
        }

        return null;
    }

    private void resize() {
        int newCapacity = table.length * 2;

        Node<K, V>[] old = table;
        table = new Node[newCapacity];
        size = 0;

        for (Node<K, V> node : old) {
            while (node != null) {
                put(node.key, node.value);
                node = node.next;
            }
        }
    }
}

class Node<K, V> {
    K key;
    V value;
    Node<K, V> next;

    public Node(K key, V value, Node<K, V> next) {
        this.key = key;
        this.value = value;
        this.next = next;
    }
}