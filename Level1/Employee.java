package JavaClassDObject.Level1;

class Employee {
    String name;
    int id;
    double salary;

    // Constructor
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Method to display details
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name       : " + name);
        System.out.println("Salary     : ₹" + salary);
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Mehak Sharma", 101, 45000);
        emp.display();
    }
}

