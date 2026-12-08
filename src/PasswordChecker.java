import java.util.Scanner;

public class PasswordChecker {

    static int calculateScore(String password) {
        int score = 0;
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[0-9].*")) score++;
        if (password.matches(".*[^a-zA-Z0-9].*")) score++;
        return score;
    }

    static String rate(int score) {
        if (score <= 2) return "Weak";
        if (score <= 4) return "Medium";
        return "Strong";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a password to test: ");
        String password = scanner.nextLine();

        int score = calculateScore(password);
        System.out.println("Score: " + score + "/6");
        System.out.println("Strength: " + rate(score));
        scanner.close();
    }
}