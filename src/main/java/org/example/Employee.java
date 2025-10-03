package org.example;

public class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private String middleName;
    private int department; // отдел (целое число, например: 1, 2, 3...)
    private double salary;

    // Конструктор
    public Employee(int id, String firstName, String lastName, String middleName, int department, double salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.department = department;
        this.salary = salary;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getMiddleName() { return middleName; }
    public int getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(int department) { this.department = department; }

    // Удобный метод для ФИО
    public String getFullName() {
        return lastName + " " + firstName + " " + middleName;
    }

    @Override
    public String toString() {
        return String.format("ID: %d, ФИО: %s, Отдел: %d, ЗП: %.2f", id, getFullName(), department, salary);
    }
}