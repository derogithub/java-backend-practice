package day1;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 题目 9：泛型 + 多态综合题
 * 实现一个缓存系统：
 * <p>
 * interface Cache<K, V>
 * 实现：
 * <p>
 * MemoryCache<K, V>
 * 支持 put / get / remove
 * 进阶：
 * <p>
 * 加入 LRU 机制
 * 用泛型保证类型安全
 */
public class Subject9 {
    static void main(String[] args) {
        Cache<String, String> cache = new MemoryCache<>(3);

        cache.put("A", "Apple");
        cache.put("B", "Banana");
        cache.put("C", "Cat");

        cache.get("A"); //访问，变成最近使用

        cache.put("D", "Dog"); //触发LRU淘汰

        System.out.println(cache);
    }
}

interface Cache<K, V> {
    void put(K key, V value);

    V get(K key);

    void remove(K key);
}

class MemoryCache<K, V> implements Cache<K, V> {

    private final int maxSize;
    private final Map<K, V> map;

    public MemoryCache(int maxSize) {
        this.maxSize = maxSize;
        this.map = new LinkedHashMap<>(maxSize, 0.75f, true){
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > MemoryCache.this.maxSize;
            }
        };
    }


    @Override
    public synchronized void put(K key, V value) {
        map.put(key, value);
    }

    @Override
    public synchronized V get(K key) {
        return map.get(key);
    }

    @Override
    public void remove(K key) {
        map.remove(key);
    }

    @Override
    public synchronized String toString() {
        return map.toString();
    }
}