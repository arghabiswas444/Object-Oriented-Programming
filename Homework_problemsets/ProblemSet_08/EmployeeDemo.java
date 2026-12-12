package Homework_problemsets.ProblemSet_08;

class Employee {
    public String name, department;
    public int id;

    Employee(String name, int id, String dept) {
        this.name = name;
        this.id = id;
        department = dept;
    }

    public double calculatePay() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {
    public double fixedSalary;

    FullTimeEmployee(String name, int id, String dept, double salary) {
        super(name, id, dept);
        fixedSalary = salary;
    }

    public double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {
    public double hourlyRate;
    public int hoursWorked;

    PartTimeEmployee(String name, int id, String dept, double rate, int hours) {
        super(name, id, dept);
        hourlyRate = rate;
        hoursWorked = hours;
    }

    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {
    public String projectName;
    public double contractAmount;

    ContractEmployee(String name, int id, String dept, String project, double amount) {
        super(name, id, dept);
        projectName = project;
        contractAmount = amount;
    }

    public double calculatePay() {
        return contractAmount;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee("Rahim", 1, "IT", 30000);

        Employee e2 = new PartTimeEmployee("Karim", 2, "IT", 500, 20);

        Employee e3 = new ContractEmployee("Sam", 3, "IT", "App", 45000);

        Employee[] arr = {e1, e2, e3};

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].name + " pay: " + arr[i].calculatePay());
        }
    }
}