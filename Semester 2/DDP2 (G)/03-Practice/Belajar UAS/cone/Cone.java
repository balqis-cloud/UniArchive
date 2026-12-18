public class Cone {
    private Circle base;   // HAS-A Circle (composition)
    private double tinggi;

    public Cone(double radius, double tinggi) {
        this.base   = new Circle(radius);
        this.tinggi = tinggi;
    }

    public double getTinggi() {
        return tinggi;
    }

    public double getVolume() {
        // V = (1/3) * π * r² * h = (1/3) * base.getArea() * h
        return (1.0 / 3.0) * base.getArea() * tinggi;
    }
}