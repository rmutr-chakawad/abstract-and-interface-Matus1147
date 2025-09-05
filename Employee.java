abstract class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    abstract double calculateSalary();

    void showSalary() {
        System.out.println("ชื่อ: " + name + ", เงินเดือน: " + calculateSalary());
    }
}