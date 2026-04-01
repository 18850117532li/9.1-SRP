import java.util.List;

// 错误原因为：公共类 UserService 必须在名为 UserService.java 的文件中
public class UserService {

    // 假设 User 是一个实体类
    public void addUser(User user) {
        // 这里可以写具体逻辑
    }

    public void deleteUser(String userId) {
        // 这里可以写具体逻辑
    }

    public User getUserById(String userId) {
        // 这里可以写具体逻辑
        return null;
    }

    public List<User> getAllUsers() {
        // 这里可以写具体逻辑
        return null;
    }
}