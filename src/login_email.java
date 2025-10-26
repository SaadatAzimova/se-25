import java.io.*;
import java.util.Scanner;

public class login_email {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("login: ");
        String login = scanner.nextLine();

        String email = checkEmail(scanner, "data.txt");

        System.out.print("password: ");
        String password = scanner.nextLine();

        scanner.close();

        String content = "Login: " + login + "\nEmail: " + email + "\nPassword: " + password + "\n\n";
        saveToFile("data.txt", content);
    }

    private static String checkEmail(Scanner scanner, String filename) {
        String email;
        while (true) {
            System.out.print("email: ");
            email = scanner.nextLine();

            if (emailExists(filename, email)) {
                System.out.println("This email is already used. Please enter a different one.");
            } else {
                break;
            }
        }
        return email;
    }

    private static boolean emailExists(String filename, String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equalsIgnoreCase("Email: " + email)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return false;
    }

    private static void saveToFile(String filename, String content) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(content);
            System.out.println("Registration successful! Data saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}