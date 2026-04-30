package day1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 题目 8：设计一个不可变类
 * 实现一个不可变类：
 *
 * final class Order
 * 要求：
 *
 * 所有字段 private final
 * 不能被继承
 * 防御性拷贝
 * 线程安全
 * 思考：
 *
 * 为什么 String 是不可变的？
 * 如果字段里有 List 怎么处理？
 */
public class Subject8 {
    static void main(String[] args) {
        List<String> item = new ArrayList<>();
        item.add("电脑");
        item.add("手机");

        Order order1 = new Order("张三的订单", 1L, item);
        System.out.println(order1);

        //测试修改
        System.out.println("测试修改");
        item.add("鼠标");
        System.out.println(order1);

        //测试获取
        System.out.println("测试获取");
        List<String> item2 = order1.getItems();
//        item2.add("显示器");
        //会报错，不支持
        System.out.println(order1);

    }
}

final class Order {
    private final String name;
    private final Long id;
    private final List<String> items;


    public Order(String name, Long id, List<String> items) {
        this.name = name;
        this.id = id;
        this.items = new ArrayList<>(items);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getItems() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public String toString() {
        return "Order{id=" + id +
                ", name='" + name + '\'' +
                ", items=" + items + '}';
    }
}