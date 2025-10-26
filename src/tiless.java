//1. Создать класс Tiles (кафель), который будет содержать поля с открытым
//доступом: brand, size_h, size_w, price и метод класса getData(). В главной
//функции объявить пару объектов класса и внести данные в поля. 
//Затем отобразить их, вызвав метод getData().



class Tiles {
    public String brand;
    public int size_h;
    public int size_w;
    public int price;

    public void getData() {
        System.out.println("Brand: " + brand);
        System.out.println("Height: " + size_h + " cm");
        System.out.println("Width: " + size_w + " cm");
        System.out.println("Price: $" + price);
    }
}

public class tiless {
    public static void main(String[] args) {
        Tiles tile1 = new Tiles();
        tile1.brand = "Glass tiles";
        tile1.size_h = 10;
        tile1.size_w = 10;
        tile1.price = 20;


        tile1.getData();
    }
}