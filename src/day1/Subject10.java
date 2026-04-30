package day1;

import java.util.HashMap;
import java.util.Objects;

/**
 * 题目 10（偏面试追问）
 * 写代码验证：
 * <p>
 * User u1 = new User(1L, "A");
 * User u2 = new User(1L, "A");
 * <p>
 * System.out.println(u1.equals(u2)); // ?
 * System.out.println(u1 == u2);      // ?
 * 然后：
 * <p>
 * 把 id 改成可变字段：
 * <p>
 * u1.setId(2L);
 * 思考：
 * <p>
 * 如果 User 是 HashMap key 会发生什么？
 * 为什么 key 应该不可变？
 */
public class Subject10 {
    static void main(String[] args) {
        UserC u1 = new UserC(1L, "u1");
        UserC u2 = new UserC(1L, "u2");

        System.out.println(u1.equals(u2)); //true
        System.out.println(u1 ==u2);      //false，比较的是指针

        u1.setId(2L);
        System.out.println(u1.equals(u2)); //false，id变了
        System.out.println(u1 ==u2);      //false

        HashMap<UserC, UserC> map = new HashMap<>();
        map.put(u1, u1); //2 u1
        map.put(u2, u2); //1 u2
        System.out.println(map.get(u1));
        System.out.println(map); //{UserC{id=1, name=u2}=UserC{id=1, name=u2}, UserC{id=2, name=u1}=UserC{id=2, name=u1}}
        //改u1的id
        System.out.println("改u1的id");
        u1.setId(1L);
        System.out.println(map.get(u1)); //取到的是u2
        System.out.println(map.get(u2)); //取到的是u2
        System.out.println(map); //{UserC{id=1, name=u2}=UserC{id=1, name=u2}, UserC{id=1, name=u1}=UserC{id=1, name=u1}}
    }
}

class UserC {
    private Long id;
    private String name;

    public UserC(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof UserC)) return false;
        UserC u = (UserC) obj;
        return Objects.equals(id, u.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "UserC{id=" + id + ", name=" + name + "}";
    }
}
