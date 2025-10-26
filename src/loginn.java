
import java.util.ArrayList;

class User {
    String name;
    String email;
    String password;

    User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }
}

public class UserManager {
    private ArrayList<User> users = new ArrayList<>();

    public void registerUser(String name, String email, String password) {
        for (User u : users) {
            if (u.email.equals(email)) {
                System.out.println("Такой email уже существует!");
                return;
            }
        }
        users.add(new User(name, email, password));
        System.out.println("Пользователь " + name + " зарегистрирован!");
    }

    public void login(String email, String password) {
        for (User u : users) {
            if (u.email.equals(email) && u.password.equals(password)) {
                System.out.println("Login successful!");
                return;
            }
        }
        System.out.println("Invalid credentials!");
    }

    public void getAllUsers() {
        if (users.isEmpty()) {
            System.out.println("Нет пользователей.");
            return;
        }
        for (User u : users) {
            System.out.println(u.name + " (" + u.email + ")");
        }
    }

    public void deleteUser(String email) {
        for (User u : users) {
            if (u.email.equals(email)) {
                users.remove(u);
                System.out.println("Пользователь " + u.name + " удалён.");
                return;
            }
        }
        System.out.println("Пользователь не найден!");
    }

    public static void loginn(String[] args) {
        UserManager manager = new UserManager();
        manager.registerUser("Elza", "elza@mail.com", "12345");
        manager.registerUser("Alex", "alex@mail.com", "qwerty");
        manager.login("elza@mail.com", "12345");
        manager.login("alex@mail.com", "wrong");
        manager.getAllUsers();
        manager.deleteUser("alex@mail.com");
        manager.getAllUsers();
    }
}