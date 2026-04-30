package day1;

public class Subject2 {
    public static void main(String[] args) {
        System.out.println("题目 2：== 与 equals 验证题");

        String a = "abc";
        String b = new String("abc");
        String c = "abc";

        System.err.println(a == b); //a的数据会放到常量池，b放在堆上
        System.err.println(a == c); //俩都用常量池内的同一个，节省空间
        System.err.println(a.equals(b)); // true,比较的是值
        /*
        结果
        false
        true
        true */

        System.err.println("Int 测试");
        Integer intA = 100;
        Integer intB = 100;
        Integer intC = 200;
        Integer intD = 200;
        System.err.println(intA == intB);
        System.err.println(intC == intD); //用不到常量池,所以是false,常量池只到-128到127

        System.err.println(intA.equals(intB));
        System.err.println(intC.equals(intD));
        /*
        true
        false
        true
        true
         */


    }
}
