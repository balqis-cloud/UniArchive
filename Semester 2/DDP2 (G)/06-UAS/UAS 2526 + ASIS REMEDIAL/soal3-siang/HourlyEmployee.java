public class HourlyEmployee extends Employee {
    private double hourlyWage;
    private int totalHour;
 
    public HourlyEmployee(String id, String name, double hourlyWage, int totalHour){
        super(id, name);    
        this.hourlyWage=hourlyWage;
        this.totalHour=totalHour;
    }
 
    public double getHourlyWage(){
        return hourlyWage;
    }
 
    public int getTotalHour(){
        return totalHour;
    }

    @Override
    public String getType() {
        return "hourly";
    }
    
    @Override
    public double getFinalSalary(){
        return hourlyWage*totalHour;       
    }

    @Override 
    public String toString() {
        return "Employee: " + getName() + ", type: " + getType() + ", total hour: " + getTotalHour() + ", salary: " + String.format("%.0f", getFinalSalary());
    }
}
