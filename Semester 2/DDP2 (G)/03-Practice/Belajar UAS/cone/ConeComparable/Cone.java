public class Cone implements Comparable<Cone> {
    private Circle base;
    private double tinggi;

    public Cone(double radius, double tinggi) {
        this.base   = new Circle(radius);
        this.tinggi = tinggi;
    }

    public double getTinggi()  { return tinggi; }
    public double getVolume()  { return (1.0 / 3.0) * base.getArea() * tinggi; }

    @Override
    public int compareTo(Cone other) {
        return Double.compare(this.getVolume(), other.getVolume());
        // ascending → this dulu, other belakangan
        // kalau mau descending: Double.compare(other.getVolume(), this.getVolume())
    }
}