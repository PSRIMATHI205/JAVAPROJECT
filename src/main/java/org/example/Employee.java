package org.example;

public class Employee {
    int emp_id ;
    String emp_name ;
    String dept;
    int salary ;
    String city ;

    public Employee(int emp_id, String emp_name, String dept, int salary, String city) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.dept = dept;
        this.salary = salary;
        this.city = city;
    }

    public int getEmp_id() {
        return emp_id;
    }

    public String getEmp_name() {
        return emp_name;
    }

    public String getDept() {
        return dept;
    }

    public int getSalary() {
        return salary;
    }

    public String getCity() {
        return city;
    }

}
