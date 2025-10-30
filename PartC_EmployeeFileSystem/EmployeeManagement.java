package partc;
import java.io.*;
import java.util.*;
public class EmployeeManagement {
    static File file = new File("employees.txt");
    public static void addEmployee(Scanner sc) {
        try (FileWriter fw = new FileWriter(file, true)) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter department: ");
            String dept = sc.nextLine();
            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(sc.nextLine());
            fw.write(name + "," + dept + "," + salary + "\n");
        } catch (IOException e) { e.printStackTrace(); }
    }
    public static void displayEmployees() {
        if (!file.exists()) {
            System.out.println("No records found.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                System.out.println("Name: " + parts[0] + ", Department: " + parts[1] + ", Salary: " + parts[2]);
            }
        } catch (IOException e) { e.printStackTrace(); }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add Employee\n2. Display Employees\n3. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine();
            if (choice.equals("1")) addEmployee(sc);
            else if (choice.equals("2")) displayEmployees();
            else if (choice.equals("3")) break;
            else System.out.println("Invalid");
        }
        sc.close();
    }
}
