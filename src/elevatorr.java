/******************************************************************************

 Условие:
 В доме есть лифт, который может двигаться между этажами от 1 до N.
 У лифта есть очередь вызовов (этажи, куда его вызвали).
 Нужно реализовать класс Elevator, который умеет:
 Инициализироваться количеством этажей N.
 Принимать вызовы методом call(floor) — добавляет этаж в очередь.
 Выполнять движение методом move() —
 лифт едет к ближайшему этажу из очереди (по модулю разницы),
 перемещается туда, удаляет этот этаж из очереди и сообщает, куда приехал.
 Метод status() возвращает текущий этаж и очередь вызовов.

 *******************************************************************************/
import java.io.*;
import java.util.*;


class Elevator {
    private int currentFloor;
    private int totalFloors;
    private List<Integer> queue;

    public Elevator(int totalFloors) {
        this.totalFloors = totalFloors;
        this.currentFloor = 1;
        this.queue = new ArrayList<>();
    }

    public void call(int floor) {
        if (floor >= 1 && floor <= totalFloors && !queue.contains(floor)) {
            queue.add(floor);
            System.out.println("call added to the order list " + floor);
        } else {
            System.out.println("wrong floor or already in the order");
        }
    }

    public void move() {
        if (queue.isEmpty()) {
            System.out.println("order is emty. elevator is still.");
            return;
        }

        int nearest = queue.get(0);
        int minDistance = Math.abs(currentFloor - nearest);

        for (int floor : queue) {
            int distance = Math.abs(currentFloor - floor);
            if (distance < minDistance) {
                minDistance = distance;
                nearest = floor;
            }
        }

        currentFloor = nearest;
        queue.remove(Integer.valueOf(nearest));
        System.out.println("Лифт приехал на этаж " + currentFloor);
    }

    public void status() {
        System.out.println("current floor: " + currentFloor);
        System.out.println("calls order: " + queue);
    }
}
public class elevatorr
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество этажей: ");
        int n = scanner.nextInt();

        Elevator elevator = new Elevator(n);

        while (true) {
            System.out.println("\n1 - call");
            System.out.println("2 - move");
            System.out.println("3 - show status");
            System.out.println("0 - exit");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("enter  call floor: ");
                    int floor = scanner.nextInt();
                    elevator.call(floor);
                    break;
                case 2:
                    elevator.move();
                    break;
                case 3:
                    elevator.status();
                    break;
                case 0:
                    System.out.println("exit.");
                    return;
                default:
                    System.out.println("wrong.");
            }
        }

    }
}