package employee.service.impl;

import employee.dto.Employee;
import employee.service.EmployeeService;

public class PermanenetEmployeeService extends EmployeeService {
    @Override
    public String paySalary() {
        return "Salary is on company's payroll and the amount is 500000";
    }

    @Override
    public void getInformation(Employee employee) {
        System.out.println("New Implementation");
    }
}
