package courseenrollment;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class MainSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Course> courses = new ArrayList<>();
        List<Student> students = new ArrayList<>();
        List<Enrollment> enrollments = new ArrayList<>();

        int choice;
        do {
            System.out.println("\n===== ONLINE COURSE ENROLLMENT SYSTEM =====");
            System.out.println("1. Add Course");
            System.out.println("2. Add Student");
            System.out.println("3. Enroll in Course");
            System.out.println("4. Make Payment");
            System.out.println("5. Display Courses");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter Course ID: ");
                    String cid = sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Fee: ");
                    double fee = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter Capacity: ");
                    int cap = Integer.parseInt(sc.nextLine());
                    courses.add(new Course(cid, cname, fee, cap));
                    System.out.println("Course added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter Student Email: ");
                    String semail = sc.nextLine();
                    System.out.print("Premium student? (y/n): ");
                    String ans = sc.nextLine();
                    if (ans.equalsIgnoreCase("y")) {
                        System.out.print("Enter discount percentage: ");
                        double disc = Double.parseDouble(sc.nextLine());
                        students.add(new PremiumStudent(sname, semail, disc));
                    } else {
                        students.add(new Student(sname, semail));
                    }
                    System.out.println("Student added successfully!");
                    break;

                case 3:
                    if (students.isEmpty() || courses.isEmpty()) {
                        System.out.println("Add students and courses first!");
                        break;
                    }
                    System.out.println("Available Students:");
                    for (int i = 0; i < students.size(); i++) {
                        System.out.println((i + 1) + ". " + students.get(i));
                    }
                    System.out.print("Select student: ");
                    int sid = Integer.parseInt(sc.nextLine()) - 1;

                    System.out.println("Available Courses:");
                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println((i + 1) + ". " + courses.get(i));
                    }
                    System.out.print("Select course: ");
                    int coid = Integer.parseInt(sc.nextLine()) - 1;

                    Course selectedCourse = courses.get(coid);
                    if (selectedCourse.getCapacity() <= 0) {
                        System.out.println("Sorry, course is full!");
                    } else {
                        Enrollment e = new Enrollment(students.get(sid), selectedCourse);
                        enrollments.add(e);
                        selectedCourse.reduceCapacity();
                        System.out.println("Enrollment successful! Please make payment to confirm.");
                    }
                    break;

                case 4:
                    if (enrollments.isEmpty()) {
                        System.out.println("No enrollments yet!");
                        break;
                    }
                    System.out.println("Pending Enrollments:");
                    for (int i = 0; i < enrollments.size(); i++) {
                        Enrollment e = enrollments.get(i);
                        if (!e.isPaid()) {
                            System.out.println((i + 1) + ". " + e.getStudent().getName() + " - " + e.getCourse().getCourseName());
                        }
                    }
                    System.out.print("Select enrollment to pay for: ");
                    int pid = Integer.parseInt(sc.nextLine()) - 1;
                    Enrollment selEnroll = enrollments.get(pid);

                    double amount = selEnroll.getStudent().getPayableFee(selEnroll.getCourse());
                    selEnroll.setPaid(true);
                    Payment p = new Payment(selEnroll, amount);
                    Receipt r = p.generateReceipt();
                    r.display();
                    break;

                case 5:
                    if (courses.isEmpty()) {
                        System.out.println("No courses available!");
                    } else {
                        System.out.println("\n--- Course List ---");
                        for (Course c : courses) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting system... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);
        sc.close();
    }
}