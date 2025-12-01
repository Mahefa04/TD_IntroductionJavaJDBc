import services.UserService;
import models.User;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        UserService userService = new UserService();

        // INSERT
        userService.addUser("naruto", "naruto@konoha.com");

        // SELECT
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }
    }
}
