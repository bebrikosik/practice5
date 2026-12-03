import java.util.Random;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getStatus() {
        return " имя " + name + " зп " + salary;
    }
}

class HRManager {
    private String name;

    public HRManager(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int rollDice() {
        return new Random().nextInt(6) + 1;
    }

    public void applySalaryChange(Employee employee) {
        int dice = rollDice();
        boolean changed = false;

        if (dice == 3 || dice == 6) {
            employee.setSalary(employee.getSalary() * 0.8);
            changed = true;
        }

        System.out.println(
                "<hr " + name + " cотрудник> " + employee.getName() + " =итоги лудо-приключения= "
                        + dice + "   фортуна на его стороне? " + (changed ? "НЕТ(( " : "ДА))) ")
                        + "      финальная зп - " + employee.getSalary());
    }
}

public class practice5 {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Тимурджон(поломойка)", 350);
        Employee employee2 = new Employee("Виталик", 676767);
        Employee employee3 = new Employee("Натали", 12341234);

        HRManager hr = new HRManager("Анатолий");
        HRManager hr2 = new HRManager("Андранник");
        HRManager hr3 = new HRManager("Баронесса");

        hr.applySalaryChange(employee1);
        hr2.applySalaryChange(employee2);
        hr3.applySalaryChange(employee3);

        System.out.println("Итоги по лудо-зп: ");
        System.out.println(employee1.getStatus());
        System.out.println(employee2.getStatus());
        System.out.println(employee3.getStatus());
    }
}