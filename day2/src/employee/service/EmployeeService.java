package employee.service;

import employee.dto.Employee;

public abstract class EmployeeService {

    public abstract String paySalary(); //method declaration

     public void getInformation(Employee employee) {
        System.out.println(employee);
    }

}
