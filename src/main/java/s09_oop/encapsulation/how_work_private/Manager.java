package s09_oop.encapsulation.how_work_private;

public class Manager {


    private String name;
    private double salary;

    public Manager(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void compare(Employee first, Employee second) {
        // System.out.println(first.salary);
        System.out.println(first.getSalary());
    }
}
