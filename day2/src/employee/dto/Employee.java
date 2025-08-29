package employee.dto;

import java.util.Objects;

//pojo class
public class Employee {

    private int id; //Integer, Float, Long etc are wrapper classes
    private String name;
    private Address address;
    private String employeeType;

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + address +
                ", employeeType='" + employeeType + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, employeeType);

        /**
         * "abc" , "xyz"
         * hashcode - 1234, 1234
         * "abc", "abc"
         * 1234, 1234
         * "abc", "def"
         * 1234,  4567
         */
    }
}
