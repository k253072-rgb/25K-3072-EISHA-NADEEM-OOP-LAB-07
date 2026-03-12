package LabTask07;
class Employee{
    void calculateSalary(){
        System.out.println("Salary Calculation for Employees");
    }
}
class Manager extends Employee{
    void calculateSalary(){
        int salary = 200000;
        int overtime = 10000;
        int totalSalary = salary + overtime;
        System.out.println("Manager Salary: Rs. " + totalSalary);
    }
}
class Developer extends Employee{
    void calculateSalary(){
        int salary = 90000;
        int bonus = 30000;
        int totalSalary = salary + bonus;
        System.out.println("Developer Salary: Rs. " + totalSalary);
    }
}
class Intern extends Employee{
    void calculateSalary(){
        int stipend = 20000;
        System.out.println("Intern Stipend: Rs. " + stipend);
    }
}
public class Company {
    public static void main(String[] args){
        Employee e1 = new Manager();
        e1.calculateSalary();
        Employee e2 = new Developer();
        e2.calculateSalary();
        Employee e3 = new Intern();
        e3.calculateSalary();
    }
}
