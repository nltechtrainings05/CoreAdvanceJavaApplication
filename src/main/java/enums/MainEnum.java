package enums;

public class MainEnum {
    static void main() {
        CarCategory cc = CarCategory.Hatchback;
        switch (cc){
            case Hatchback:
                System.out.println("Hatchback car");
                break;
            case Sedan:
                System.out.println("Sedan car");
                break;
            case Suv:
                System.out.println("Suv car");
                break;
            default:
                System.out.println("Invalid car category");
        }

        Laptop laptop = Laptop.MacBook;
        System.out.println(laptop.getPrice());

        Laptop lenovo = Laptop.Lenovo;
        System.out.println(lenovo.getPrice());
    }
}
