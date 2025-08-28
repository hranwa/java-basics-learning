package org1;

import employee.Employee;

public class Organization {
     int orgId;
    String name;

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setId(5);
        System.out.println(employee.getId());
        //System.out.println(employee.na);
        //Address address = new Address();
        Org3 org = new Org3();
        Org2 hcl = new Org2();
        hcl.setId(10);
        Org2 ey = new Org2();
        ey.setId(20);
        System.out.println(hcl.getId());
        System.out.println(ey.getId());
    }
}
