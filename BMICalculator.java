import java.util.*;

public class BMICalculator {

    static void run(Scanner sc, User u) {
        
        if (u.height == 0 || u.weight == 0) {
            System.out.println("\n--- Enter your details for BMI ---");
            u.age    = askInt(sc,    " Age (years)  : ", 10, 120);
            u.height = askDouble(sc, " Height (cm)  : ", 50, 300);
            u.weight = askDouble(sc, " Weight (kg)  : ", 10, 500);
            System.out.print(" Gender (M/F) : "); u.gender = sc.nextLine().trim().toUpperCase();
        }

        double bmi = u.weight / Math.pow(u.height / 100.0, 2);
        double hm  = u.height / 100.0;
        double low  = 18.5 * hm * hm;
        double high = 24.9 * hm * hm;

        System.out.println("\n--- BMI RESULT ---");
        System.out.printf(" Height   : %.1f cm%n",  u.height);
        System.out.printf(" Weight   : %.1f kg%n",  u.weight);
        System.out.printf(" BMI      : %.2f%n",     bmi);
        System.out.println(" Category : " + category(bmi));
        System.out.printf(" Healthy Range: %.1f kg – %.1f kg%n", low, high);
    }

    static String category(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25.0) return "Normal / Healthy";
        if (bmi < 30.0) return "Overweight";
        return                 "Obese";
    }

   
    static int askInt(Scanner sc, String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.println("[!] Enter " + min + " – " + max);
            } catch (Exception e) { System.out.println("[!] Numbers only."); }
        }
    }

    static double askDouble(Scanner sc, String msg, double min, double max) {
        while (true) {
            System.out.print(msg);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.printf("[!] Enter %.0f – %.0f%n", min, max);
            } catch (Exception e) { System.out.println("[!] Numbers only."); }
        }
    }
}
