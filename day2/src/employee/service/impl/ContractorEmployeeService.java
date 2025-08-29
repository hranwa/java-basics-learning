package employee.service.impl;

import employee.service.EmployeeService;

public class ContractorEmployeeService extends EmployeeService {

    @Override
    public String paySalary() {
        return "Salary would be on vendor's payroll and the amount is 5000";
    }

}
