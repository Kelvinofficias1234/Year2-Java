class Employee {
    private double salary;

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        }
    }
}

public class Exercise48 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setSalary(1200.0);
        emp.setSalary(-200.0);
        System.out.println("Salary: " + emp.getSalary());
    }
}
