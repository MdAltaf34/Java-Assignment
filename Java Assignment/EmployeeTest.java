class Employee {
     String firstName,lastName;
     double monthlySalary;

    public Employee(String f, String l, double m) {
        setFirstName(f);
        setLastName(l);
        setMonthlySalary(m);
        
    }

    public void setFirstName(String f) {
        this.firstName = f;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setLastName(String l) {
        this.lastName = l;
    }

    public String getLastName() {
        return lastName;
    }

    public void setMonthlySalary(double m) {
        if (m >= 0) {
            this.monthlySalary = m;
        }
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }
    public void display() {
            System.out.println(getFirstName()+" "+getLastName()+"'s yearly salary is "+12*getMonthlySalary());
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee("Altaf", "Hossain", 9000);
        Employee e2 = new Employee("Rajiv", "Kumer", 8000);
        e1.display();
        e2.display();
        e1.setMonthlySalary(e1.getMonthlySalary() * 1.1);
        e2.setMonthlySalary(e2.getMonthlySalary() * 1.1);
        System.out.println("\nSalary after 10% rise");
        e1.display();
        e2.display();
    }
}