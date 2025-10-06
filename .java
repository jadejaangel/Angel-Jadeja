import java.util.Arrays;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;
    float[] marks = new float[3];

    public Student(int id, String name, String department, float[] marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public float getAverage() {
        float sum = 0;
        for (float m : marks) {
            sum += m;
        }
        return sum / marks.length;
    }

    public String getGrade() {
        float avg = getAverage();
        if (avg >= 85) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 65) return "C";
        else if (avg >= 55) return "D";
        else return "F";
    }

    public void showInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Average: " + String.format("%.2f", getAverage()));
        System.out.println("Grade: " + getGrade());
        System.out.println("--------------------------");
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many students? ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for student " + (i + 1));
            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String dept = sc.nextLine();

            float[] marks = new float[3];
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter mark " + (j + 1) + ": ");
                marks[j] = sc.nextFloat();
            }
            sc.nextLine(); // consume newline

            students[i] = new Student(id, name, dept, marks);
        }

        System.out.println("\nStudent Information:\n");
        for (Student s : students) {
            s.showInfo();
        }

        sc.close();
    }
}