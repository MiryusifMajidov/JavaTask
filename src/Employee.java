public class Employee {
    String name;
    double salary;
    Address address;

    Employee(String name, double salary, Address address) {
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    void showEmployeeDetails() {
        System.out.println("Name: " + name +
                ", Salary: " + salary +
                ", Address: " + address.street + ", " +
                address.city + ", " + address.zipcode);
    }
}
