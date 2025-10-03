package org.example;

public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // Добавляем сотрудников
        book.addEmployee(new Employee(1, "Иван", "Иванов", "Иванович", 1, 50000));
        book.addEmployee(new Employee(2, "Петр", "Петров", "Петрович", 2, 60000));
        book.addEmployee(new Employee(3, "Анна", "Сидорова", "Алексеевна", 1, 55000));

        // Выводим всё
        book.printAllEmployees();

        // Статистика
        System.out.println("Общая зарплата: " + book.getTotalSalary());
        System.out.println("Средняя зарплата: " + book.getAverageSalary());
        System.out.println("Мин. ЗП: " + book.findEmployeeWithMinSalary().getFullName());
        System.out.println("Макс. ЗП: " + book.findEmployeeWithMaxSalary().getFullName());

        // Изменяем
        book.updateSalary("Иванов Иван Иванович", 52000);
        book.updateDepartment("Сидорова Анна Алексеевна", 2);

        // По отделам
        book.printEmployeesByDepartment();

        // Удаляем
        book.removeEmployee("Петров Петр Петрович");
    }
}