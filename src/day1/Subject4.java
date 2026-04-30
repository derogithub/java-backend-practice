package day1;

import java.util.HashMap;

/**
 * 题目 4：泛型设计题
 * 实现一个通用仓库类：
 *
 * class Repository<T>
 * 要求：
 *
 * 支持 add(T obj)
 * 支持 findById(Long id)
 * 支持 delete(T obj)
 * 进阶：
 *
 * T 必须有 getId() 方法
 * 不能使用强制类型转换
 * 思考：
 *
 * 怎么约束 T 必须有 getId()？
 * 用接口 + 泛型怎么设计？
 */

public class Subject4 {
    static void main() {
        System.out.println("Subject4 ---- 自写版");
        Repository<Users> repo = new Repository<Users>();
        Users userA = new Users(1L, "A");
        repo.add(userA);
        Users findUser = repo.findById(1L);
        System.out.println(findUser.getName());
        repo.delete(userA);
        Users findUserAgain = repo.findById(1L);
        System.out.println(findUserAgain);
    }
}

interface MustGetId {
    Long getId();
}

class Repository<T extends MustGetId> {
    private final HashMap<Long, T> map = new HashMap<>();

    public void add(T obj) {
        map.put(obj.getId(), obj);
    }

    public T findById(Long id) {
        return map.get(id);
    }

    public void delete(T obj) {
        map.remove(obj.getId());
    }
}

class Users implements MustGetId {
    private Long id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;

    public Users(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }
}