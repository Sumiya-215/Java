import java.util.*;

// Student class
class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class main {

    static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        list.add(new Student(id, name, marks));
        System.out.println("✅ Student Added Successfully!\n");
    }

    // View Students
    static void viewStudents() {
        if (list.isEmpty()) {
            System.out.println("⚠ No students found.\n");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student s : list) {
            System.out.println("ID: " + s.id + ", Name: " + s.name + ", Marks: " + s.marks);
        }
        System.out.println();
    }

    // Sort by Marks
    static void sortByMarks() {
        Collections.sort(list, (a, b) -> a.marks - b.marks);
        System.out.println("✅ Sorted by Marks!\n");
    }

    // Sort by ID (for Binary Search)
    static void sortById() {
        Collections.sort(list, (a, b) -> a.id - b.id);
    }

    // Binary Search by ID
    static int binarySearch(int key) {
        int low = 0, high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (list.get(mid).id == key)
                return mid;
            else if (list.get(mid).id < key)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    // Search Student
    static void searchStudent() {
        if (list.isEmpty()) {
            System.out.println("⚠ No students to search.\n");
            return;
        }

        sortById(); // must sort before binary search

        System.out.print("Enter ID to search: ");
        int key = sc.nextInt();

        int index = binarySearch(key);

        if (index != -1) {
            Student s = list.get(index);
            System.out.println("✅ Found: ID=" + s.id + ", Name=" + s.name + ", Marks=" + s.marks + "\n");
        } else {
            System.out.println("❌ Student Not Found.\n");
        }
    }

    // Delete Student
    static void deleteStudent() {
        if (list.isEmpty()) {
            System.out.println("⚠ No students to delete.\n");
            return;
        }

        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        boolean removed = list.removeIf(s -> s.id == id);

        if (removed)
            System.out.println("✅ Student Deleted!\n");
        else
            System.out.println("❌ Student Not Found.\n");
    }

    // Main Menu
    public static void main(String[] args) {

        while (true) {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Sort by Marks");
            System.out.println("4. Search by ID (Binary Search)");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    sortByMarks();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("👋 Exiting...");
                    return;
                default:
                    System.out.println("❌ Invalid choice!\n");
            }
        }
    }
}
