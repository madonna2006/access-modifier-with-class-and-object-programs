// Q3: Employee Salary Processing - Employee, FullTimeEmployee, PartTimeEmployee, Intern

class Employee {
    private String name;
    private String employeeId;
    private String department;

    public Employee(String name, String employeeId, String department) {
        this.name = name;
        this.employeeId = employeeId;
        this.department = department;
    }

    public String getName() { return name; }
    public String getEmployeeId() { return employeeId; }
    public String getDepartment() { return department; }

    public double calculateSalary() {
        return 0;
    }

    public void displaySalarySlip() {
        System.out.println("--- Salary Slip ---");
        System.out.println("Name       : " + name);
        System.out.println("ID         : " + employeeId);
        System.out.println("Department : " + department);
        System.out.printf("Net Salary : Rs.%.2f%n", calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    private double basicSalary;
    private double hra;       // House Rent Allowance
    private double ta;        // Travel Allowance
    private double pf;        // Provident Fund deduction

    public FullTimeEmployee(String name, String id, String dept,
                            double basicSalary, double hra, double ta, double pf) {
        super(name, id, dept);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.ta = ta;
        this.pf = pf;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + hra + ta - pf;
    }

    @Override
    public void displaySalarySlip() {
        super.displaySalarySlip();
        System.out.println("Type       : Full-Time");
        System.out.println("Basic: Rs." + basicSalary + " | HRA: Rs." + hra
                + " | TA: Rs." + ta + " | PF Deduction: Rs." + pf);
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, String id, String dept, double hourlyRate, int hoursWorked) {
        super(name, id, dept);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void displaySalarySlip() {
        super.displaySalarySlip();
        System.out.println("Type         : Part-Time");
        System.out.println("Hourly Rate  : Rs." + hourlyRate + " | Hours Worked: " + hoursWorked);
    }
}

class Intern extends Employee {
    private double monthlyStipend;
    private int projectBonus;

    public Intern(String name, String id, String dept, double monthlyStipend, int projectBonus) {
        super(name, id, dept);
        this.monthlyStipend = monthlyStipend;
        this.projectBonus = projectBonus;
    }

    @Override
    public double calculateSalary() {
        return monthlyStipend + projectBonus;
    }

    @Override
    public void displaySalarySlip() {
        super.displaySalarySlip();
        System.out.println("Type          : Intern");
        System.out.println("Stipend: Rs." + monthlyStipend + " | Project Bonus: Rs." + projectBonus);
    }
}

public class Q3_EmployeeSalaryProcessing {
    public static void main(String[] args) {
        Employee[] employees = {
            new FullTimeEmployee("Alice", "E001", "Engineering", 60000, 15000, 3000, 7200),
            new PartTimeEmployee("Bob", "E002", "Marketing", 350, 80),
            new Intern("Charlie", "E003", "Design", 15000, 2000)
        };

        for (Employee emp : employees) {
            emp.displaySalarySlip();
            System.out.println();
        }
    }
}
