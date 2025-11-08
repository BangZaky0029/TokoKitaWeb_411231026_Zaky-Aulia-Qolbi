package service;

import model.User;
import java.util.*;

public class UserService {
    private static List<User> users = new ArrayList<>();

    public static boolean isEmailTaken(String email) {
        return users.stream().anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
    }

    public static boolean isUsernameTaken(String username) {
        return users.stream().anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
    }

    public static void register(String username, String email, String password) {
        String hashed = PasswordUtil.hash(password);
        users.add(new User(username, email, hashed));
    }

    public static User login(String username, String password) {
        String hashed = PasswordUtil.hash(password);
        return users.stream()
            .filter(u -> u.getUsername().equals(username) && u.getPasswordHash().equals(hashed))
            .findFirst().orElse(null);
    }
}
