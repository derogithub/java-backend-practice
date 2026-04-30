package day1;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Subject1{
    public static void main(String[] args) {
        System.out.println("xxxxx");

        Set<User> userSet = new HashSet<User>();
        userSet.add(new User(1L, "Zhao", "zhao@ee.com"));
        userSet.add(new User(1L, "Qian", "Qian@ee.com"));

        System.out.println("Set 的 size: " + userSet.size());
    }
}

class User {
    public Long id;
    public String name;
    public String email;

    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User)) return false;
        User user = (User)obj;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }

}