public class MainClass {
    public static void main(String[] args) {

        
        Employee e1 = new Employee(1, "John", 30000);
        Employee e2 = new Employee(2, "Alice", 45000);
        Employee e3 = new Employee(3, "Bob", 40000);

       
        System.out.println("Employee 1: " + e1.id + " " + e1.name + " " + e1.salary);
        System.out.println("Employee 2: " + e2.id + " " + e2.name + " " + e2.salary);
        System.out.println("Employee 3: " + e3.id + " " + e3.name + " " + e3.salary);

        
        Employee highest = e1;

        if (e2.salary > highest.salary) {
            highest = e2;
        }

        if (e3.salary > highest.salary) {
            highest = e3;
        }

        
        System.out.println("\nEmployee with Highest Salary:");
        System.out.println(highest.id + " " + highest.name + " " + highest.salary);
    }
}
