
import java.util.ArrayList;
import java.util.Scanner;

class Course {
    int id;
    String name;
    int credits;

    Course(int id, String name, int credits) {
        this.id = id;
        this.name = name;
        this.credits = credits;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + credits);
    }
}

public class CourseRegistrationSystem {

    static ArrayList<Course> courses = new ArrayList<>();
    static ArrayList<Course> registered = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static void addCourses() {
        courses.add(new Course(101, "Java Programming", 4));
        courses.add(new Course(102, "Python Programming", 3));
        courses.add(new Course(103, "Database Management", 4));
        courses.add(new Course(104, "Computer Networks", 3));
        courses.add(new Course(105, "Cloud Computing", 3));
    }

    static void displayCourses() {
        System.out.println("\nAvailable Courses:");
        System.out.println("ID | Course Name | Credits");

        for (Course c : courses) {
            c.display();
        }
    }

    static void registerCourse() {
        displayCourses();

        System.out.print("\nEnter Course ID to register: ");
        int id = sc.nextInt();

        for (Course c : courses) {
            if (c.id == id) {

                if (registered.contains(c)) {
                    System.out.println("Already Registered!");
                    return;
                }

                registered.add(c);
                System.out.println("Course Registered Successfully!");
                return;
            }
        }

        System.out.println("Invalid Course ID!");
    }

    static void dropCourse() {
        System.out.print("\nEnter Course ID to drop: ");
        int id = sc.nextInt();

        for (Course c : registered) {
            if (c.id == id) {
                registered.remove(c);
                System.out.println("Course Dropped Successfully!");
                return;
            }
        }

        System.out.println("Course Not Found!");
    }

    static void viewRegisteredCourses() {
        if (registered.isEmpty()) {
            System.out.println("\nNo Courses Registered.");
            return;
        }

        System.out.println("\nYour Registered Courses:");

        for (Course c : registered) {
            c.display();
        }
    }

    public static void main(String[] args) {

        addCourses();

        System.out.println("===== COURSE REGISTRATION SYSTEM =====");

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        int choice;

        do {
            System.out.println("\n1. Display Available Courses");
            System.out.println("2. Register Course");
            System.out.println("3. Drop Course");
            System.out.println("4. View Registered Courses");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayCourses();
                    break;

                case 2:
                    registerCourse();
                    break;

                case 3:
                    dropCourse();
                    break;

                case 4:
                    System.out.println("\nStudent Name: " + studentName);
                    System.out.println("Student ID: " + studentId);
                    viewRegisteredCourses();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
