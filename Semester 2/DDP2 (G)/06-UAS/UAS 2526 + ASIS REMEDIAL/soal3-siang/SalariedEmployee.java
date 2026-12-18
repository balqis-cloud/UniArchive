public class SalariedEmployee extends Employee {
    private double basicSalary;
    private double taxPercentage;
    
    private String[] ID = getId().split("#");
 
    public SalariedEmployee(String id, String name, double basicSalary, double taxPercentage){
        super(id, name);    
        this.basicSalary=basicSalary;
        this. taxPercentage=taxPercentage;
    }
  
    public double getBasicSalary() {
        return basicSalary;
    }
 
    public double getTaxPercentage() {
        return taxPercentage;
    }
    
    public double getTunjangan() {
        int howLong = java.time.Year.now().getValue() - Integer.parseInt(ID[1]);

        if (howLong < 5) {
            if (isIT()) {
                return 500000;
            } else {
                return 400000;
            }
        } 
        
        else if (howLong >= 5 && howLong <= 10) {
            if (isIT()) {
                return 1000000;
            } else {
                return 800000;
            }
        }

        else if (howLong > 10) {
            if (isIT()) {
                return 1500000;
            }
        }

        return 1200000;
    }

    public boolean isIT() {
        if (ID[0].equals("IT")) {
            return true;
        }
        return false;
    }

    @Override
    /* 3b: implement this method */
    public double getFinalSalary() {
        return (getBasicSalary() + getTunjangan()) * (1 - getTaxPercentage());
    }

    @Override
    public String getType() {
        return "salaried";
    }

    @Override
    public String toString() {
        return "Employee: " + getName() + ", type: " + getType() + ", id: " + getId() + ", salary: " + String.format("%.0f", getFinalSalary());
    }
}
