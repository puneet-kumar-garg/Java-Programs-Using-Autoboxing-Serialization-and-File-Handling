package partb;
import java.io.*;
import java.util.*;
public class SerializeStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter grade: ");
        double grade = sc.nextDouble();
        Student s = new Student(id, name, grade);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"))) {
            oos.writeObject(s);
        } catch (IOException e) { e.printStackTrace(); }
        System.out.println("Serialized successfully.");
        sc.close();
    }
}
