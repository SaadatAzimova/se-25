import java.io.*;
import java.util.*;
public class filter
{
    public static void main(String[] args) {
        /**/
        try (FileWriter writer = new FileWriter("numbers.txt")) {
            Random random = new Random();

            for (int i = 0; i < 20; i++) {
                writer.write(random.nextInt(100) + 1 + "\n");
            }
            System.out.println("'numbers.txt' is filled .");
        }
        catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }
        /**/
        List<Integer> numbers = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File("numbers.txt"))) {
            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
                numbers.removeIf(n -> n % 2 != 0);
                Collections.sort(numbers);
            }
        } catch (FileNotFoundException e) {
            System.out.println("not found: " + e.getMessage());
            return;
        }
        /**/
        try (FileWriter writer = new FileWriter("result.txt")) {
            for (int n : numbers) {
                writer.write(n + "\n");
            }
            System.out.println("\nsaved 'result.txt'.");
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }



    }
}