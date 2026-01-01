interface BonusEligible {
    double calculateBonus();
}

abstract class Employee {
    protected int id;
    protected String name;
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public abstract double calculateSalary();
    public void showInfo() {
        System.out.println("ID: " + this.id + " | Ten: " + this.name);
    }
}

class FullTimeEmployee extends Employee implements BonusEligible {
    private double baseSalary;
    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }
    @Override
    public double calculateSalary() {
        return this.baseSalary;
    }
    @Override
    public double calculateBonus() {
        return this.baseSalary * 0.1;
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private double workingHour;
    public PartTimeEmployee(int id, String name, double hourlyRate, double workingHour) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.workingHour = workingHour;
    }
    @Override
    public double calculateSalary() {
        return this.hourlyRate * this.workingHour;
    }
}

public class Gioi1 {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];
        employees[0] = new FullTimeEmployee(1, "Nguyen Van A", 1000.0);
        employees[1] = new PartTimeEmployee(2, "Tran Van B", 10.0, 50);
        employees[2] = new FullTimeEmployee(3, "Le Thi C", 2000.0);
        System.out.println("--- HE THONG TINH LUONG NHAN VIEN ---");
        for (Employee e : employees) {
            System.out.println("---------------------------");

            // In thong tin co ban
            e.showInfo();

            // In luong
            System.out.printf("Luong: %.2f\n", e.calculateSalary());

            // Neu co thuong -> in thuong
            if (e instanceof BonusEligible) {
                double bonus = ((BonusEligible) e).calculateBonus();
                System.out.printf("Thuong: %.2f\n", bonus);
                System.out.printf("-> Tong thuc lanh: %.2f\n", (e.calculateSalary() + bonus));
            } else {
                System.out.println("(Khong co thuong)");
            }
        }
    }
}