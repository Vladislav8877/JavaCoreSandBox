package s08_structure.external;

import s08_structure.company.Employee;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. ВЫЗОВ СТАТИКИ (до создания любого объекта) ===");
        Employee.printCompanyRules();

        System.out.println("\n=== 2. ПЕРЕГРУЗКА КОНСТРУКТОРОВ ===");
        Employee e1 = new Employee("Vladislav","Java Backend",180_000.0);
        Employee e2 = new Employee("Maria");
        Employee e3 = new Employee();

        System.out.println(e1.name + " -> ЗП: " + e1.getSalary());
        System.out.println(e2.name + " -> ЗП: " + e2.getSalary());
        System.out.println(e3.name + " -> ЗП: " + e3.getSalary());

        System.out.println("\n=== 3. ПЕРЕГРУЗКА МЕТОДОВ ===");
        // Java сама выбирает нужный метод по ТИПАМ и КОЛИЧЕСТВУ аргументов:
        e1.addBonus(20_000.0);                        // Вызовет addBonus(double)
        e1.addBonus(15_000.0,"Релиз в сроки"); // Вызовет addBonus(double, String)
        e1.addBonus(10);                              // Передали int -> вызовет addBonus(int)
        System.out.println("Итоговая ЗП " + e1.name + ": " + e1.getSalary());

        System.out.println("\n=== 4. РАННИЙ RETURN В VOID-МЕТОДЕ ===");
        e2.setSalary(-5000); // Сработает проверка и ранний return
        e2.setSalary(95_000);

        System.out.println("\n=== 5. ДОСТУП ИЗ ЧУЖОГО ПАКЕТА (не наследник) ===");
        // Видно ТОЛЬКО public:
        System.out.println("public name: " + e1.name);
        System.out.println("public getSalary(): " + e1.getSalary());

        // Всё остальное скрыто — раскомментируй по очереди и посмотри ошибки:
        // System.out.println(e1.department);  // protected — нельзя (мы не наследник и другой пакет)
        // System.out.println(e1.internalId);  // package-private — нельзя (другой пакет)
        // System.out.println(e1.salary);      // private — нельзя

        System.out.println("\n=== 6. ТЕСТ НАСЛЕДНИКА ИЗ ДРУГОГО ПАКЕТА ===");
        RemoteEmployee remote = new RemoteEmployee("Дмитрий", "DevOps", 200_000.0);
        remote.checkSubclassAccess();

        System.out.println("\n=== 7. СТАТИКА ПОСЛЕ СОЗДАНИЯ 4 ОБЪЕКТОВ ===");
        // Счётчик nextId общий на весь класс, поэтому он вырос для всех созданных объектов:
        Employee.printCompanyRules();
    }
}