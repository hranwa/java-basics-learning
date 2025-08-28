package employee;

public class EmployeeMain {

    public static void main(String[] args) {
        Employee employee1 = new Employee();
        employee1.setHero(true);
        System.out.println(employee1.isHero());
        Employee employee2 = new Employee(1, "shalu");
        System.out.println(employee2.getName());
        employee2.setSalary(50000);

        EmployeeSalaryService employeeSalaryService = new EmployeeSalaryService();
        employeeSalaryService.paySalary(employee2.getSalary());
    }

}


