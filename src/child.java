import java.util.Scanner;

class Children {
    private String name;
    private String sname;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void inputData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = scanner.nextLine();
        System.out.print("Enter surname: ");
        sname = scanner.nextLine();
        System.out.print("Enter age: ");
        age = scanner.nextInt();
        scanner.nextLine();
    }

    public void getData() {
        System.out.println("Name: " + name);
        System.out.println("Surname: " + sname);
        System.out.println("Age: " + age);
    }
}

public class child {
    public static void main(String[] args) {
        Children child1 = new Children();

        System.out.println("Enter data for child:");
        child1.inputData();

        System.out.println("\nData of children:");
        child1.getData();
    }
}