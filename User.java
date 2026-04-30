public class User {

    String name, username, password, email, phone;
    int    age;
    double height, weight;
    String gender   = "";
    String activity = "";

    public User(String name, String username, String password, String email, String phone) {
        this.name     = name;
        this.username = username;
        this.password = password;
        this.email    = email;
        this.phone    = phone;
    }
}
