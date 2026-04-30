package day1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * 题目 5：泛型擦除验证题
 * 写代码验证：
 *
 * List<String> list1 = new ArrayList<>();
 * List<Integer> list2 = new ArrayList<>();
 *
 * System.out.println(list1.getClass() == list2.getClass()); // ?
 * 然后：
 *
 * 用反射往 List 里放一个 Integer。
 *
 * 要求：
 *
 * 写代码实现
 * 解释为什么能放进去
 * 解释泛型擦除原理
 */

public class Subject5 {
    static void main(String[] args) {
        System.out.println("自写版");

        List<String> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        System.out.println(list1.getClass() == list2.getClass());
        // true
        // java的泛型，是类型擦除。可以理解为不记录具体类型，会记录为Object，或者泛型extend的上界类型
        // 所以在底层，它们是同一个东西。
        // 那么，类型的检查是在什么时候做的呢？是在编译的时候检查的。
        // 所以，反射（也就是运行时做的工作）是不会检查的，就可以放进去数据
        // 再换句话说，泛型“不是代码”，代码已经是另一个东西了，泛型“是数据”，是记录下来的信息

        //泛型的实现，还有一种，是模板展开，如C++，就是泛型类型有几种，就生成几套代码，各用各的
        //但是，这样就会有大量的代码
        //实际上，类型擦除和模板展开，是两个极端。一个丢失类型信息，一个代码量大
        //很多语言都是混合的/折中的，做了很多优化的

        list1.add("abc");
        Method method = null;
        try {
            method = list1.getClass().getMethod("add", Object.class);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
        try {
            method.invoke(list1, 100);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
        for (Object i : list1) {
            System.out.println(i + " : " + i.getClass());
        }
    }
}
