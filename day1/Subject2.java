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


    }
}
