public class Employee{
    private String employeeName;
    private int employeeId;
    private double basicSalary;

    public static String companyName = "Google";

    public Employee(String employeeName, int employeeId, double basicSalary){
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }

    void annualSalary(){
        double annualSalary = basicSalary * 12;
        System.out.println(annualSalary);
    }
    static void changeCompanyName(String newName){
        companyName = newName;
    }
    void displayEmployeeInfo(){
        System.out.println(employeeName);
        System.out.println(employeeId);
        System.out.println(basicSalary);
        System.out.println(companyName);
    }
}
public void main(String [] args){
    Employee employee1 = new Employee("Jack", 001, 50000.00);
    Employee employee2 = new Employee("Jane", 002, 40000.00);
    employee2.displayEmployeeInfo();
    employee1.changeCompanyName("Lenovo");
    employee1.displayEmployeeInfo();
}
