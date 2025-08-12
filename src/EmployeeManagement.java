import java.util.*;
import java.util.stream.Collectors;

public class EmployeeManagement {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("Employee added!");
    }

    public void removeEmployee(int id) throws Exception {
        boolean found = false;
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                employees.remove(i);
                found = true;
                break;
            }
        }
        if (!found) {
            throw new Exception("Employee not found!");
        }
    }


    public void updateEmployee(int id, String name, String dept, double salary) throws Exception {
        Employee emp = findById(id);
        emp.setName(name);
        emp.setDepartment(dept);
        emp.setSalary(salary);
    }

    public void displayAll() {
        employees.forEach(System.out::println);
    }

    public Employee findById(int id) throws Exception {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new Exception("Employee not found!");
    }


    public List<Employee> getAll() {
        return employees;
    }

    public void load(List<Employee> list) {
        this.employees = list;
    }
    public List<Employee> filterByDepartment(String department) {
        return employees.stream().filter(e -> e.getDepartment().equalsIgnoreCase(department)).collect(Collectors.toList());
    }

    public List<Employee> sortBySalary() {
        return employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).collect(Collectors.toList());
    }



}
