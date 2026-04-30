package day1;

/**
 *  题目 7：重写规则验证题
 * 写一个父类：
 *
 * class Parent {
 *     public Number getValue() {
 *         return 1;
 *     }
 * }
 * 写子类：
 *
 * class Child extends Parent {
 *     // 重写 getValue
 * }
 * 要求：
 *
 * 子类返回类型可以改成什么？
 * 能不能改成 Object？
 * 写代码验证协变返回类型
 */
public class Subject7 {
    static void main(String[] args) {
        System.out.println(new Parent().getValue());
        System.out.println(new Child1().getValue());
        System.out.println(new Child2().getValue());
        System.out.println(new Child3().getValue());

        //协变返回类型（Covariant Return Type）
        //子类重写，返回类型可以是原来类型的子类

        //为什么需要协变返回类型
        //为了子类能返回自己的类型，比如重写的clone/builder方法
    }
}

class Parent {
    public Number getValue() {
        System.out.println("Parent");
        return 1;
    }
}

class Child1 extends Parent{
    @Override
    public Number getValue() {
        System.out.println("返回Number 重写");
        return 2;
    }
}

class Child2 extends Parent{
    @Override
    public Integer getValue() {
        System.out.println("返回Integer");
        return 3;
    }
}

class Child3 extends Parent{
    //java: Child3中的getValue()无法覆盖Parent中的getValue()
    //  返回类型java.lang.Object与java.lang.Number不兼容
    /*
    @Override
    public Object getValue() {
        System.out.println("返回Object");
        return 4;
    }
     */
}