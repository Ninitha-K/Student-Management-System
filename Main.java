import java.util.*;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
System.out.println("2. View Students");
System.out.println("3. Search by Roll Number");
System.out.println("4. Search by Name");
System.out.println("5. Update Student");
System.out.println("6. Delete Student");
System.out.println("7. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchByRoll();
                    break;

                case 4:
                    searchByName();
                    break;

                case 5:
    updateStudent();
    break;

case 6:
    deleteStudent();
    break;

case 7:
    System.out.println("Thank You!");
    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void addStudent() {

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Maths Mark: ");
        int maths = sc.nextInt();

        System.out.print("Enter Science Mark: ");
        int science = sc.nextInt();

        System.out.print("Enter English Mark: ");
        int english = sc.nextInt();

        Student s = new Student(
                roll,
                name,
                maths,
                science,
                english);

        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        System.out.println("\nROLL\tNAME\tTOTAL\tAVERAGE");

        for (Student s : students) {

            System.out.println(
                    s.rollNo + "\t" +
                    s.name + "\t" +
                    s.getTotal() + "\t" +
                    s.getAverage());
        }
    }
    static void searchByRoll() {

    System.out.print("Enter Roll Number: ");
    int roll = sc.nextInt();

    boolean found = false;

    for (Student s : students) {

        if (s.rollNo == roll) {

            System.out.println("\nStudent Found");
            System.out.println("Roll No : " + s.rollNo);
            System.out.println("Name : " + s.name);
            System.out.println("Maths : " + s.maths);
            System.out.println("Science : " + s.science);
            System.out.println("English : " + s.english);
            System.out.println("Total : " + s.getTotal());

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found");
    }
  }
  static void searchByName() {

    sc.nextLine();

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    boolean found = false;

    for (Student s : students) {

        if (s.name.equalsIgnoreCase(name)) {

            System.out.println("\nStudent Found");
            System.out.println("Roll No : " + s.rollNo);
            System.out.println("Name : " + s.name);
            System.out.println("Maths : " + s.maths);
            System.out.println("Science : " + s.science);
            System.out.println("English : " + s.english);
            System.out.println("Total : " + s.getTotal());

            found = true;
        }
    }

    if (!found) {
        System.out.println("Student Not Found");
    }
}
static void updateStudent() {

    System.out.print("Enter Roll Number to Update: ");
    int roll = sc.nextInt();

    boolean found = false;

    for (Student s : students) {

        if (s.rollNo == roll) {

            System.out.print("New Maths Mark: ");
            s.maths = sc.nextInt();

            System.out.print("New Science Mark: ");
            s.science = sc.nextInt();

            System.out.print("New English Mark: ");
            s.english = sc.nextInt();

            System.out.println("Student Updated Successfully!");

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found");
    }
}
static void deleteStudent() {

    System.out.print("Enter Roll Number to Delete: ");
    int roll = sc.nextInt();

    boolean found = false;

    Iterator<Student> it = students.iterator();

    while (it.hasNext()) {

        Student s = it.next();

        if (s.rollNo == roll) {

            it.remove();

            System.out.println("Student Deleted Successfully!");

            found = true;
            break;
        }
    }

    if (!found) {
        System.out.println("Student Not Found");
    }
}
}