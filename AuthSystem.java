import java.util.*;

public class AuthSystem {

    static Map<String, User> users = new HashMap<>();

    static void register(Scanner sc) {
        System.out.println("\n=== REGISTER ===");
        System.out.print("Full Name : "); String name = sc.nextLine().trim();
        System.out.print("Username  : "); String username = sc.nextLine().trim();

        if (users.containsKey(username)) {
            System.out.println("[!] Username already taken!");
            return;
        }

        System.out.print("Email     : "); String email = sc.nextLine().trim();
        System.out.print("Phone     : "); String phone = sc.nextLine().trim();
        System.out.print("Password  : "); String password = sc.nextLine().trim();

        users.put(username, new User(name, username, password, email, phone));
        System.out.println("[+] Registered successfully! Please login.");
    }

   
    static User login(Scanner sc) {
        System.out.println("\n=== LOGIN ===");
        System.out.println("You can login with username, email, or phone.");
        System.out.print("ID       : "); String id   = sc.nextLine().trim();
        System.out.print("Password : "); String pass = sc.nextLine().trim();

        for (User u : users.values()) {
            boolean match = u.username.equals(id) || u.email.equals(id) || u.phone.equals(id);
            if (match && u.password.equals(pass)) {
                System.out.println("[+] Welcome, " + u.name + "!");
                return u;
            }
        }

        System.out.println("[!] Wrong username or password.");
        return null;
    }
}
