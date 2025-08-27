package DSA;

public class car {
    static int model;
    int manufacture_year;
    String color;
    String name;
    double price;

    car(int m, int myear, String c, String n, double p) {
        this.model = m;
        this.manufacture_year = myear;
        this.color = c;
        this.name = n;
        this.price = p;
    }

    public String cardetails() {
        return model + manufacture_year + color + name + price;
    }

}
