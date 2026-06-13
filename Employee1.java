class Employee {
    // Private fields
    private int employeeId;
    private String employeeName;
    private double salary;

    // Getter methods
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    // Setter methods
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

public class Employee1 {
    public static void main(String[] args) {
        Employee emp = new Employee();

        // Setting values
        emp.setEmployeeId(101);
        emp.setEmployeeName("John");
        emp.setSalary(50000);

        // Getting and displaying values
        System.out.println("Employee ID: " + emp.getEmployeeId());
        System.out.println("Employee Name: " + emp.getEmployeeName());
        System.out.println("Salary: " + emp.getSalary());
    }
}