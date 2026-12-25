class Employee {
        int employeeID;
        String employeeName;
        double monthlySalary;
}

public class Main{
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.employeeID=32;
        e1.employeeName="Kartik";
        e1.monthlySalary=2000;
        double annualSalary = e1.monthlySalary*12;


        System.out.println("---------------------------");
        System.out.println("Employee Name: "+e1.employeeName);
        System.out.println("Employee ID: "+e1.employeeID);
        System.out.println("Employee Annual Salary: "+annualSalary);
        System.out.println("---------------------------");

    }

}