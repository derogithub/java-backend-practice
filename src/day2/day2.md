很好 👍
我们专门围绕 **Day 2：集合框架 + HashMap 原理**

这套题会覆盖：

* HashMap 结构理解
* put / resize 逻辑
* hash 扰动函数
* equals + hashCode 协作
* 链表转红黑树条件
* LinkedHashMap
* 高频词统计
* 设计能力

你按顺序做，不要跳。

---

# 🔥 题 1：手写一个简化版 HashMap（核心题）

实现一个最简单的 HashMap：

```java
public class MyHashMap<K, V> {
    
    public void put(K key, V value) { }
    
    public V get(K key) { }
}
```

要求：

1. 使用数组 + 链表
2. 初始容量 16
3. 使用 `hash & (n - 1)` 定位 index
4. 支持 key 冲突
5. 不需要实现 resize（第一版）

⚠ 不允许直接使用 java.util.HashMap

---

## 进阶 1：

给 MyHashMap 加上：

* size()
* remove()

---

## 进阶 2：

实现 resize：

* 当 size > capacity * 0.75
* 扩容为原来的 2 倍
* 重新计算 index

面试重点：

* 为什么容量必须是 2 的幂？
* 为什么扩容必须重新计算 index？

---

# 🔥 题 2：模拟 HashMap 冲突

写测试代码：

1. 构造 100 个 key
2. 故意让 hashCode() 全部返回 1
3. 放入 HashMap

问题：

* 时间复杂度会变成多少？
* JDK8 如何优化？
* 为什么链表长度 > 8 才转红黑树？

---

# 🔥 题 3：实现 LRU 缓存（LinkedHashMap 版）

实现：

```java
class LRUCache<K, V>
```

要求：

1. 指定最大容量
2. 超出容量时淘汰最久未访问数据
3. 支持 get / put

限制：

* 必须基于 LinkedHashMap 实现
* 不能手写双向链表

面试点：

* accessOrder 参数的作用
* removeEldestEntry 原理

---

# 🔥 题 4：手写 LRU（不使用 LinkedHashMap）

实现一个 LRU：

结构：

* HashMap<K, Node>
* 双向链表

要求：

* O(1) get
* O(1) put

这是大厂高频题。

---

# 🔥 题 5：高频词统计（工程题）

给定一段文本：

```java
String text = "apple banana apple orange apple banana";
```

要求：

1. 统计每个单词出现次数
2. 按出现次数降序排序
3. 返回前 2 个高频词

必须使用：

* HashMap
* Stream 或排序 Comparator

进阶：

* 时间复杂度是多少？
* 如果文本是 10GB 怎么处理？

---

# 🔥 题 6：HashMap 扩容推演题

假设：

* 初始容量 16
* loadFactor = 0.75

问题：

1. 第一次扩容发生在插入第几个元素？
2. 扩容后容量是多少？
3. 为什么 JDK8 扩容时不需要重新 hash？

要求：

* 写代码验证
* 打印 threshold

---

# 🔥 题 7：实现一个支持 null key 的 Map

要求：

1. 允许 key = null
2. 只能有一个 null key
3. 行为类似 HashMap

思考：

* 为什么 HashMap 允许 null key？
* 为什么 ConcurrentHashMap 不允许？

---

# 🔥 题 8：Set 底层原理验证

写代码验证：

```java
Set<String> set = new HashSet<>();
```

问题：

1. HashSet 底层是什么？
2. 为什么 add 返回 boolean？
3. 为什么不能存重复元素？

写代码验证：

* 重复元素会不会调用 equals？
* 调用几次？

---

# 🔥 题 9：设计一个“分桶统计器”

实现：

```java
class Counter {
    void add(String key);
    int get(String key);
}
```

要求：

1. 使用 Map 存储
2. 支持并发安全版本
3. 对比 synchronized 和 ConcurrentHashMap 实现

---

# 🔥 题 10：面试官连环问（思考题）

回答以下问题，并用代码验证：

1. HashMap 为什么线程不安全？
2. JDK7 扩容为什么可能死循环？
3. 为什么 ConcurrentHashMap 不允许 null？

---

# 🔥 建议你今天做：

必做：

* 题 1（简版 HashMap）
* 题 3（LinkedHashMap LRU）
* 题 5（高频词统计）

做完你会：

* 真正理解 HashMap 结构
* 能讲清扩容机制
* 能讲清冲突处理
* 能讲清链表转红黑树

---

如果你愿意，我可以：

* 给你出一套“HashMap 面试连环追问版”
* 或者下一阶段：并发容器专题训练

你想继续往：

* HashMap 深挖
* 并发容器
* 线程池

哪个方向深入？
