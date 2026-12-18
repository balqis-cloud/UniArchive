public abstract class Employee {
    private String id;
    private String name;

    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
    }
 
    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public abstract double getFinalSalary();

    public abstract String getType();

    public abstract String toString();
}
