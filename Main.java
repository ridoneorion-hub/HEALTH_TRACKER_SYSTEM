import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static User current = null;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("       HEALTH TRACKER  - SYSTEM");
            System.out.println("========================================");
            System.out.println(" 1. Register");
            System.out.println(" 2. Login");
            System.out.println(" 3. Exit");
            System.out.print(" Choice: ");
            String c = sc.nextLine().trim();

            if      (c.equals("1")) AuthSystem.register(sc);
            else if (c.equals("2")) { current = AuthSystem.login(sc); if (current != null) dashboard(); }
            else if (c.equals("3")) { System.out.println("Goodbye!"); break; }
            else    System.out.println("[!] Enter 1, 2 or 3.");
        }
    }

    static void dashboard() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println(" DASHBOARD  [" + current.username + "]");
            System.out.println("========================================");
            System.out.println(" 1. View My Profile");
            System.out.println(" 2. BMI Calculator");
            System.out.println(" 3. Logout");
            System.out.print(" Choice: ");
            String c = sc.nextLine().trim();

            if      (c.equals("1")) viewProfile();
            else if (c.equals("2")) BMICalculator.run(sc, current);
            else if (c.equals("3")) { System.out.println("Logged out."); break; }
            else    System.out.println("[!] Enter 1 – 3.");
        }
    }

    static void viewProfile() {
        System.out.println("\n--- MY PROFILE ---");
        System.out.println(" Name     : " + current.name);
        System.out.println(" Username : " + current.username);
        System.out.println(" Email    : " + current.email);
        System.out.println(" Phone    : " + current.phone);
        if (current.height > 0)
            System.out.printf(" Height   : %.1f cm  |  Weight: %.1f kg%n", current.height, current.weight);
    }
}
