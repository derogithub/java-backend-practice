package day1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 题目 6：通配符设计题（中级）
 * 实现一个方法：
 *
 * public static void printAll(List<?> list)
 * 要求：
 *
 * 可以打印任何类型的 List
 *
 * 再实现一个方法：
 *
 * 可以往 List 里添加 Integer
 * 但不允许添加其他类型
 * 你需要使用：
 *
 * ? extends
 * ? super
 * 思考 PECS 原则。
 */
public class Subject6 {

    static void main(String[] args) {
        System.out.println("自写版");
        System.out.println("printAll");
        List<Integer> list1 = Arrays.asList(1,2,3,4);
        List<String> list2 = Arrays.asList("a","b","c");

        printAll(list1);
        printAll(list2);

        System.out.println("加数字");
        //Number中加数字
        List<Number> numList = new ArrayList<>();
        add(numList);
        System.out.println(numList);

        //Object中加数字
        List<Object> objList = new ArrayList<>();
        add(objList);
        System.out.println(objList);

    }

    /**
     * 可以打印任何类型的 List
     * @param list
     */
    public static void printAll(List<?> list) {
        for (Object o : list) {
            System.out.println(o);
        }
    }

    /**
     * 给可以加数字的list加数字
     * @param list1
     */
    public static void add(List<? super Integer> list1) {
        list1.add(12);
        list1.add(34);
    }
}
