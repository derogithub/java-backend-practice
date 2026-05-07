package day2;

import java.util.HashMap;

public class Subject2 {
    static void main(String[] args) {
        HashMap<OneKey, Integer> map = new HashMap<>();

        for (int i = 0; i < 10; i++) {
            map.put(new OneKey(i), i);
        }

        System.out.println(map.get(new OneKey(5)));

        //hash冲突，会以链表形式存，性能会差
        //hashmap的实现时数组+链表。为了优化性能，链表>8会先加数组数量（这样会分散），数组>64，在把链表改成红黑树
    }
}

class OneKey {
    private int value;


    public OneKey(int value) {
        this.value = value;
    }

    @Override
    public int hashCode() {
        return 1;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof OneKey)) {
            return false;
        }

        OneKey other = (OneKey) obj;
        return this.value == other.value;
    }
}
