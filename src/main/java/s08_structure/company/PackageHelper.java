package s08_structure.company;

class PackageHelper {
    public static void main(String[] args) {
        Employee emp = new Employee("Алексей", "Backend", 150_000.0);

        System.out.println("=== Проверка доступа ВНУТРИ ТОГО ЖЕ пакета (oop.company) ===");

        // 1. public — ДОСТУПНО
        System.out.println("public name: " + emp.name);

        // 2. protected — ДОСТУПНО (мы в одном пакете, даже без наследования!)
        System.out.println("protected department: " + emp.department);
        emp.printDepartmentInfo();

        // 3. package-private — ДОСТУПНО (мы в одном пакете)
        System.out.println("package-private internalId: " + emp.internalId);
        emp.printInternalAudit();

        // 4. private — НЕДОСТУПНО (даже внутри своего пакета)
        // Раскомментируй строки ниже, чтобы увидеть красную ошибку в IDEA:
        // System.out.println(emp.salary);
        // emp.logAction("тест");
    }
}