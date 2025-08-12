import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManagement manager = new EmployeeManagement();

        try {
            manager.load(EmployeeFileHandler.loadFromFile());
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }

        boolean run = true;
        while (run) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Display All");
            System.out.println("5. Save & Exit");
            System.out.println("6. Filter by Department");
            System.out.println("7. Sort by Salary");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Dept: ");
                        String dept = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        manager.addEmployee(new Employee(id, name, dept, salary));
                    }
                    case 2 -> {
                        System.out.print("Enter ID to remove: ");
                        int id = sc.nextInt();
                        manager.removeEmployee(id);
                        System.out.println("Employee removed.");
                    }
                    case 3 -> {
                        System.out.print("Enter ID to update: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String name = sc.nextLine();
                        System.out.print("New Dept: ");
                        String dept = sc.nextLine();
                        System.out.print("New Salary: ");
                        double salary = sc.nextDouble();
                        manager.updateEmployee(id, name, dept, salary);
                        System.out.println("Employee updated.");
                    }
                    case 4 -> manager.displayAll();
                    case 5 -> {
                        EmployeeFileHandler.saveToFile(manager.getAll());
                        System.out.println("Data saved. Exiting...");
                        run = false;
                    }
                    case 6 -> {
                        System.out.print("Enter department to filter: ");
                        String dept = sc.nextLine();
                        List<Employee> filtered = manager.filterByDepartment(dept);
                        if (filtered.isEmpty()) {
                            System.out.println("No employees found in " + dept);
                        } else {
                            filtered.forEach(System.out::println);
                        }
                    }
                    case 7 -> {
                        System.out.println("Employees sorted by salary (ascending):");
                        manager.sortBySalary().forEach(System.out::println);
                    }
                    default -> System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

    }
}
