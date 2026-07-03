class Employee {

    private int id;
    private int salary;
    private String name;

    Employee(int id, int salary, String name) {

        this.id = id;
        this.salary = salary;
        this.name = name;
    }


    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }
    public void setId(int id) {
        this.id = id;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class EmployeeClass {

    public static void main(String[] args) {

        Employee e = new Employee(12, 34055, "Rahul");

        System.out.println(
                e.getId() + " " +
                e.getName() + " " +
                e.getSalary()
        );

        e.setName("Amit");

        System.out.println(e.getName());
    }
}