package employee;

public class Employee {

    public Employee(){

    }

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Employee(int id, float marks) {
        this.id = id;
        this.marks = marks;
    }

    private int id;
    private String name; // String is an object in java
    private long salary; //byte,short,int, long
    private float marks; //float, double
    private char isNew;  // Y/N

    private String[] books;
    private static String company;

    private boolean isHero;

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

    public long getSalary() {
        return salary;
    }

    public void setSalary(long salary) {
        this.salary = salary;
    }

    public float getMarks() {
        return marks;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public char getIsNew() {
        return isNew;
    }

    public void setIsNew(char isNew) {
        this.isNew = isNew;
    }

    public String[] getBooks() {
        return books;
    }

    public void setBooks(String[] books) {
        this.books = books;
    }

    public static String getCompany() {
        return company;
    }

    public static void setCompany(String company) {
        Employee.company = company;
    }

    public boolean isHero() {
        return isHero;
    }

    public void setHero(boolean hero) {
        isHero = hero;
    }


}


