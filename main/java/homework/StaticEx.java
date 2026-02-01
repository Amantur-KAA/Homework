package homework;

public class StaticEx {

    static int carCount = 0;
    String model;

    public StaticEx(String model) {
        this.model = model;
        carCount++;
    }

    public static void main(String[] args) {
        StaticEx car1 = new StaticEx("BMW");
        StaticEx car2 = new StaticEx("Audi");
        StaticEx car3 = new StaticEx("Tesla");

        System.out.println("Total cars created: " + carCount);
        System.out.println("Car1 model: " + car1.model);
        System.out.println("Car2 model: " + car2.model);
        System.out.println("Car3 model: " + car3.model);
    }
}