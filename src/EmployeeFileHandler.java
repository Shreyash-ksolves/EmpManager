import java.io.*;
import java.util.*;

public class EmployeeFileHandler {
    private static final String FILE = "employees.txt";

    public static void saveToFile(List<Employee> employees) throws IOException {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(FILE));
            for (Employee emp : employees) {
                writer.write(emp.getId() + "," + emp.getName() + "," + emp.getDepartment() + "," + emp.getSalary() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (writer != null) {
                writer.close();
            }
        }

    }
    public static List<Employee> loadFromFile() throws IOException {
        List<Employee> employees = new ArrayList<>();
        File file = new File(FILE);
        if (!file.exists()) return employees;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 4) continue;

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String dept = parts[2];
                double salary = Double.parseDouble(parts[3]);

                employees.add(new Employee(id, name, dept, salary));
            }
        }

        return employees;
    }
}
