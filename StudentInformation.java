import java.util.Scanner;
// Interface
interface Student {
    void Display_Grade();
    void Attendance();
}
// UG Students class
class UG_Students implements Student {
    String name;
    String grade;
    int attendance;

    UG_Students(String name, String grade, int attendance) {
        this.name = name;
        this.grade = grade;
        this.attendance = attendance;
    }

    public void Display_Grade() {
        System.out.println("UG Students");
        System.out.println("Name       : " + name);
        System.out.println("Grade      : " + grade);
        System.out.println("Attendance : " + attendance + "%\n");
    }

    public void Attendance() {
        // Already shown in Display_Grade for formatting purpose
    }
}

// PG Students class
class PG_Students implements Student {
    String name;
    String grade;
    int attendance;

    PG_Students(String name, String grade, int attendance) {
        this.name = name;
        this.grade = grade;
        this.attendance = attendance;
    }

    public void Display_Grade() {
        System.out.println("PG Students");
        System.out.println("Name       : " + name);
        System.out.println("Grade      : " + grade);
        System.out.println("Attendance : " + attendance + "%\n");
    }

    public void Attendance() {
        // Already shown in Display_Grade for formatting purpose
    }
}

// Main Class
public class StudentInformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for UG Student
        System.out.println("Enter UG Student details:");
        System.out.print("Name: ");
        String ugName = sc.nextLine();
        System.out.print("Grade: ");
        String ugGrade = sc.nextLine();
        System.out.print("Attendance: ");
        int ugAttendance = sc.nextInt();
        sc.nextLine(); // consume newline

        // Input for PG Student
        System.out.println("Enter PG Student details:");
        System.out.print("Name: ");
        String pgName = sc.nextLine();
        System.out.print("Grade: ");
        String pgGrade = sc.nextLine();
        System.out.print("Attendance: ");
        int pgAttendance = sc.nextInt();

        // Create objects
        Student ug = new UG_Students(ugName, ugGrade, ugAttendance);
        Student pg = new PG_Students(pgName, pgGrade, pgAttendance);

        // Display results
        ug.Display_Grade();
        pg.Display_Grade();

        sc.close();
    }
}