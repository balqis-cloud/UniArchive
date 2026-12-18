public class Circle implements Translatable, Measurable {
    public static void main(String[] args) {

    }

    private int x;
    private int y;
    private double radius;

    public Circle(double radius, int x, int y) {
        this.radius = radius;
        this.x = x;
        this.y = y;
    }

    public double getArea(int radius) {
        return 3.14 * radius * radius;
    }
}
