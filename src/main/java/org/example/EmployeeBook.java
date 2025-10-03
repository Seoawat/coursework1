package org.example;

public class EmployeeBook {
    private static final int MAX_EMPLOYEES = 10; // или любое другое значение
    private Employee[] employees; // приватный массив — доступ только внутри класса

    // Конструктор
    public EmployeeBook() {
        this.employees = new Employee[MAX_EMPLOYEES];
    }

    // Вспомогательный метод: найти индекс сотрудника по ID или ФИО
    private int findEmployeeIndex(String fullName) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getFullName().equals(fullName)) {
                return i;
            }
        }
        return -1; // не найден
    }

    private int findEmployeeIndex(int id) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null && employees[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    // 1. Добавить нового сотрудника
    public void addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                System.out.println("Сотрудник добавлен: " + employee.getFullName());
                return;
            }
        }
        throw new IllegalStateException("Нет свободных мест для нового сотрудника!");
    }

    // 2. Удалить сотрудника по ФИО
    public void removeEmployee(String fullName) {
        int index = findEmployeeIndex(fullName);
        if (index != -1) {
            employees[index] = null;
            System.out.println("Сотрудник удалён: " + fullName);
        } else {
            System.out.println("Сотрудник не найден: " + fullName);
        }
    }

    // 3. Изменить зарплату по ФИО
    public void updateSalary(String fullName, double newSalary) {
        int index = findEmployeeIndex(fullName);
        if (index != -1) {
            employees[index].setSalary(newSalary);
            System.out.println("Зарплата обновлена для: " + fullName);
        } else {
            System.out.println("Сотрудник не найден: " + fullName);
        }
    }

    // 4. Изменить отдел по ФИО
    public void updateDepartment(String fullName, int newDepartment) {
        int index = findEmployeeIndex(fullName);
        if (index != -1) {
            employees[index].setDepartment(newDepartment);
            System.out.println("Отдел обновлён для: " + fullName);
        } else {
            System.out.println("Сотрудник не найден: " + fullName);
        }
    }

    // 5. Получить список всех сотрудников
    public void printAllEmployees() {
        System.out.println("=== Список всех сотрудников ===");
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    // 6. Сумма затрат на зарплаты
    public double getTotalSalary() {
        double total = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                total += emp.getSalary();
            }
        }
        return total;
    }

    // 7. Сотрудник с минимальной зарплатой
    public Employee findEmployeeWithMinSalary() {
        Employee minEmp = null;
        for (Employee emp : employees) {
            if (emp != null) {
                if (minEmp == null || emp.getSalary() < minEmp.getSalary()) {
                    minEmp = emp;
                }
            }
        }
        return minEmp;
    }

    // 8. Сотрудник с максимальной зарплатой
    public Employee findEmployeeWithMaxSalary() {
        Employee maxEmp = null;
        for (Employee emp : employees) {
            if (emp != null) {
                if (maxEmp == null || emp.getSalary() > maxEmp.getSalary()) {
                    maxEmp = emp;
                }
            }
        }
        return maxEmp;
    }

    // 9. Средняя зарплата
    public double getAverageSalary() {
        int count = 0;
        double total = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                total += emp.getSalary();
                count++;
            }
        }
        return count == 0 ? 0 : total / count;
    }

    // 10. Список сотрудников по отделам
    public void printEmployeesByDepartment() {
        System.out.println("=== Сотрудники по отделам ===");
        // Предположим, отделы от 1 до 5
        for (int dept = 1; dept <= 5; dept++) {
            System.out.println("Отдел " + dept + ":");
            boolean hasEmployees = false;
            for (Employee emp : employees) {
                if (emp != null && emp.getDepartment() == dept) {
                    System.out.println("  - " + emp.getFullName());
                    hasEmployees = true;
                }
            }
            if (!hasEmployees) {
                System.out.println("  (нет сотрудников)");
            }
            System.out.println();
        }
    }
}