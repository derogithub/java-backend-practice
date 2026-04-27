很好 👍
我们就围绕 **Day 1：Java 基础 & 面向对象**

覆盖：

* 类 / 接口 / 抽象类
* equals / hashCode
* == vs equals
* 泛型
* 泛型擦除

我给你出一组 **偏工程型代码题**，每道题都是真实面试可能会出的。

你先自己写代码实现，不要急着看答案。

---

# 🔥 题目 1：equals / hashCode 设计题（核心题）

### 场景

实现一个 `User` 类：

```java
class User {
    private Long id;
    private String username;
    private String email;
}
```

要求：

1. 两个 User 只要 id 相同，就认为是同一个用户
2. User 可以作为 HashMap 的 key
3. 放入 HashSet 时，不允许出现逻辑重复用户

### 你需要做：

* 正确实现 equals
* 正确实现 hashCode
* 写测试代码验证：

```java
Set<User> set = new HashSet<>();
set.add(new User(1L, "a", "a@xx.com"));
set.add(new User(1L, "b", "b@xx.com"));
System.out.println(set.size()); // 应该输出 1
```

---

# 🔥 题目 2：== 与 equals 验证题

写代码验证：

```java
String a = "abc";
String b = new String("abc");
String c = "abc";

System.out.println(a == b);       // ?
System.out.println(a == c);       // ?
System.out.println(a.equals(b));  // ?
```

要求：

1. 解释输出结果
2. 再写一个包装类 Integer 的测试
3. 解释缓存机制（-128 ~ 127）

---

# 🔥 题目 3：抽象类 vs 接口设计题

设计一个“支付系统”。

要求：

1. 所有支付方式都有：

   * pay()
   * refund()

2. 微信支付和支付宝支付：

   * 都有日志打印能力

3. 某些支付支持“分期付款”

请：

* 合理使用接口
* 合理使用抽象类
* 体现扩展性

要求：

* 结构清晰
* 不要乱继承
* 思考：哪些用接口，哪些用抽象类？

---

# 🔥 题目 4：泛型设计题

实现一个通用仓库类：

```java
class Repository<T>
```

要求：

* 支持 add(T obj)
* 支持 findById(Long id)
* 支持 delete(T obj)

进阶：

1. T 必须有 getId() 方法
2. 不能使用强制类型转换

思考：

* 怎么约束 T 必须有 getId()？
* 用接口 + 泛型怎么设计？

---

# 🔥 题目 5：泛型擦除验证题

写代码验证：

```java
List<String> list1 = new ArrayList<>();
List<Integer> list2 = new ArrayList<>();

System.out.println(list1.getClass() == list2.getClass()); // ?
```

然后：

用反射往 List<String> 里放一个 Integer。

要求：

1. 写代码实现
2. 解释为什么能放进去
3. 解释泛型擦除原理

---

# 🔥 题目 6：通配符设计题（中级）

实现一个方法：

```java
public static void printAll(List<?> list)
```

要求：

1. 可以打印任何类型的 List
2. 再实现一个方法：

   * 可以往 List 里添加 Integer
   * 但不允许添加其他类型

你需要使用：

* ? extends
* ? super

思考 PECS 原则。

---

# 🔥 题目 7：重写规则验证题

写一个父类：

```java
class Parent {
    public Number getValue() {
        return 1;
    }
}
```

写子类：

```java
class Child extends Parent {
    // 重写 getValue
}
```

要求：

1. 子类返回类型可以改成什么？
2. 能不能改成 Object？
3. 写代码验证协变返回类型

---

# 🔥 题目 8：设计一个不可变类

实现一个不可变类：

```java
final class Order
```

要求：

1. 所有字段 private final
2. 不能被继承
3. 防御性拷贝
4. 线程安全

思考：

* 为什么 String 是不可变的？
* 如果字段里有 List 怎么处理？

---

# 🔥 题目 9：泛型 + 多态综合题

实现一个缓存系统：

```java
interface Cache<K, V>
```

实现：

* MemoryCache<K, V>
* 支持 put / get / remove

进阶：

1. 加入 LRU 机制
2. 用泛型保证类型安全

---

# 🔥 题目 10（偏面试追问）

写代码验证：

```java
User u1 = new User(1L, "A");
User u2 = new User(1L, "A");

System.out.println(u1.equals(u2)); // ?
System.out.println(u1 == u2);      // ?
```

然后：

把 id 改成可变字段：

```java
u1.setId(2L);
```

思考：

* 如果 User 是 HashMap key 会发生什么？
* 为什么 key 应该不可变？

---

# 🔥 练习方式建议

你今天就做：

1️⃣ 题 1（必须）
2️⃣ 题 3（设计题）
3️⃣ 题 4（泛型约束）

写完后你可以：

* 把代码发给我
* 我帮你按“面试标准”打分
* 帮你改成工程表达版本

---

如果你愿意，下一步我可以：

👉 给你出一套“面试官连环追问版”
👉 或者给你出 Day 2（集合 + HashMap 深入）的代码题

你想继续刷哪个方向？
