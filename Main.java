
abstract class Employee {
    private int emp_id;
    private String emp_name;

    Employee(int id, String name) {
        this.emp_id = id;
        this.emp_name = name;
    }

    public String getName() {
        return emp_name;
    }

    public int getId() {
        return emp_id;
    }

    abstract void calc_salary();
}

class Full_emp extends Employee {
    int monthly_salary;

    Full_emp(int id, String name, int salary) {
        super(id, name);
        this.monthly_salary = salary;
    }

    @Override
    void calc_salary() {
        System.out.println("Full-time Employee");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Monthly Salary: " + monthly_salary);
        System.out.println("this is edited line");
        System.out.println("Annual Salary: " + (monthly_salary * 12));

    }
}

class Part_emp extends Employee {
    int hours;
    double hourly_rate;

    Part_emp(int id, String name, int hours, double rate) {
        super(id, name);
        this.hours = hours;
        this.hourly_rate = rate;
    }

    @Override
    void calc_salary() {
        double salary = hours * hourly_rate;

        System.out.println("Part-time Employee");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Total Salary: " + salary);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Full_emp(1, "Anjali", 30000);
        Employee e2 = new Part_emp(2, "Harshi", 5, 7.5);

        e1.calc_salary();
        System.out.println();

        e2.calc_salary();
    }
}
