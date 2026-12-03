package s08_structure.external;

import s08_structure.company.Employee;

public class RemoteEmployee extends Employee {

    public RemoteEmployee(String name, String department, double salary) {
        super(name, department, salary); // super(...) вызывает конструктор родительского класса Employee
    }

    public void checkSubclassAccess() {
        System.out.println("=== Проверка доступа из НАСЛЕДНИКА в другом пакете (oop.external) ===");

        // 1. public — ДОСТУПНО
        System.out.println("public name: " + this.name);

        // 2. protected — ДОСТУПНО (благодаря наследованию!)
        System.out.println("protected department: " + this.department);
        this.printDepartmentInfo();

        // 3. package-private — НЕДОСТУПНО (другой пакет!)
        // System.out.println(this.internalId);   // ОШИБКА КОМПИЛЯЦИИ
        // this.printInternalAudit();             // ОШИБКА КОМПИЛЯЦИИ

        // 4. private — НЕДОСТУПНО (видно только внутри самого Employee)
        // System.out.println(this.salary);       // ОШИБКА КОМПИЛЯЦИИ
    }
}