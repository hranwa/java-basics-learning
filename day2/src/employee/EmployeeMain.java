package employee;

import employee.dto.Address;
import employee.dto.Employee;
import employee.service.EmployeeService;
import employee.service.impl.ContractorEmployeeService;
import employee.service.impl.PermanenetEmployeeService;

public class EmployeeMain {

    public static void main(String[] args) {
        Employee employee = new Employee();
        //employee.setId();
        employee.setName("A");
        employee.setEmployeeType("Permanent");
        Address adress = new Address();
        adress.setAddressLine1("Line1");
        employee.setAddress(adress);
        System.out.println(employee);
        Employee employee2 = new Employee();
        employee2.setId(2);
        employee2.setName("B");
        employee2.setEmployeeType("Contract");
        System.out.println(employee2);
        System.out.println(employee==employee2);
        System.out.println(employee.equals(employee2));
        EmployeeService contractorEmployeeService = new ContractorEmployeeService();
        EmployeeService permanenetEmployeeService = new PermanenetEmployeeService();
        contractorEmployeeService.getInformation(employee);
        permanenetEmployeeService.getInformation(employee);
        System.out.println(contractorEmployeeService.paySalary());
        System.out.println(permanenetEmployeeService.paySalary());

    }
}
