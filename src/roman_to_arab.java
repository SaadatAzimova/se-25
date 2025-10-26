import java.util.Scanner;

public class roman_to_arab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число (от 1 до 1000): ");
        int number = scanner.nextInt();

        if (number < 1 || number > 1000) {
            System.out.println("Число должно быть от 1 до 1000.");
        } else {
            String roman = "";

            if (number == 1000) {
                roman = "M";
            } else {
                if (number >= 900) {
                    roman += "CM";
                    number -= 900;
                } else if (number >= 500) {
                    roman += "D";
                    number -= 500;
                    while (number >= 100) {
                        roman += "C";
                        number -= 100;
                    }
                } else if (number >= 400) {
                    roman += "CD";
                    number -= 400;
                } else {
                    while (number >= 100) {
                        roman += "C";
                        number -= 100;
                    }
                }

                if (number >= 90) {
                    roman += "XC";
                    number -= 90;
                } else if (number >= 50) {
                    roman += "L";
                    number -= 50;
                    while (number >= 10) {
                        roman += "X";
                        number -= 10;
                    }
                } else if (number >= 40) {
                    roman += "XL";
                    number -= 40;
                } else {
                    while (number >= 10) {
                        roman += "X";
                        number -= 10;
                    }
                }

                if (number == 9) {
                    roman += "IX";
                    number -= 9;
                } else if (number >= 5) {
                    roman += "V";
                    number -= 5;
                    while (number >= 1) {
                        roman += "I";
                        number -= 1;
                    }
                } else if (number == 4) {
                    roman += "IV";
                } else {
                    while (number >= 1) {
                        roman += "I";
                        number -= 1;
                    }
                }
            }

            System.out.println("Римская цифра: " + roman);
        }

        scanner.close();
    }
}

