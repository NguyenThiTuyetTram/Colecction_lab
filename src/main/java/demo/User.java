package demo;

import java.util.ArrayList;
import java.util.Objects;

public class User {

    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email.toLowerCase().trim(); // chuẩn hóa email (ko phân biệt hoa thường, bỏ khoảng trắng)
    }

    // So sánh chỉ dựa trên email
    @Override
    public boolean equals(Object o) {
        User user = (User) o;
        return email.equals(user.email); // nếu email trùng thì coi là cùng 1 User
    }

    // HashSet sẽ dùng hashCode để tìm bucket
    @Override
    public int hashCode() {
        return Objects.hash(email); // cùng email => cùng hashCode => cùng bucket
    }
}
