package s09_oop.encapsulation.how_work_private;

public class Employee {

    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {return salary;}

    public boolean hasSameSalary(Employee other) {
        return this.salary == other.salary;
    }
}

// Private работает на уровне класса, а не объекта.
// Код внутри класса может обращаться к private-полям
// любых экземпляров этого же класса.
// Другие классы получают доступ к данным только через
// публичные методы (например, getters и setters).