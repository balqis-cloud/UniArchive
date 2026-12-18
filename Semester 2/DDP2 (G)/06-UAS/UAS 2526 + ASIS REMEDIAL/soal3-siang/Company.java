public class Company {
    public static void main(String[] args){
        Employee[] emp=new Employee[3];
        emp[0]= new SalariedEmployee("IT#2025#001", "ani", 5000000, 0.05);
        emp[1]= new SalariedEmployee("FIN#2025#001", "bela", 5000000, 0.05);
        emp[2]= new HourlyEmployee("MAR#2020#002", "cici", 50000, 20);

        for (int i = 0; i < emp.length; i++) {
            System.out.println(emp[i].toString());
        }
    
        System.out.printf("Total salary: %.1f", computeTotalSalary(emp));
    }
 
    /* 3c: implement this method */
    public static double computeTotalSalary(Employee[] arr){
        double total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i].getFinalSalary();
        }

        return total;
    }
}
