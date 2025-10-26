import java.util.Scanner;

public class closest_num {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод массива из 3 чисел
        int[] arr = new int[3];
        System.out.println("Введите 3 числа массива:");
        for (int i = 0; i < 3; i++) {
            arr[i] = scanner.nextInt();
        }

        // Ввод числа x
        System.out.print("Введите число X: ");
        int x = scanner.nextInt();

        // Перебор всех возможных пар
        int closestSum = arr[0] + arr[1];
        int diff = Math.abs(closestSum - x);

        // Проверяем пары
        int sum2 = arr[0] + arr[2];
        if (Math.abs(sum2 - x) < diff) {
            closestSum = sum2;
            diff = Math.abs(sum2 - x);
        }

        int sum3 = arr[1] + arr[2];
        if (Math.abs(sum3 - x) < diff) {
            closestSum = sum3;
        }

        System.out.println("Сумма двух чисел массива, ближайшая к X: " + closestSum);
    }
}