
class Employee{
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        if(name != null && !name.trim().isEmpty()){
            this.name = name;
        }
        else{
            System.out.println("Invalid name !");
        }
    }

    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){
        if(salary > 0){
            this.salary = salary;
        }
        else{
            System.out.println("Invalid salary !");
        }
    }
}
public class EncapsulationEmployee {
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Ram", 50000);

        System.out.println("Employee ID "+ emp.getId());
        System.out.println("Employee Name "+ emp.getName());
        System.out.println("Employee Salary "+ emp.getSalary());

        // Updating salary
        System.out.println("Updated Salary: " + emp.getSalary());
        // Invalid salary
        emp.setSalary(-5000);
        System.out.println("Final Salary: " + emp.getSalary());


        System.out.println("Updated name: " + emp.getName());
        // Invalid salary
        emp.setName(" ");
        System.out.println("Final Salary: " + emp.getName());
        
    }
    
}
