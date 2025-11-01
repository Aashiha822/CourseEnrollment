package courseenrollment;

class Receipt {
    private Student student;
    private Course course;
    private double amount;

    public Receipt(Student student, Course course, double amount) {
        this.student = student;
        this.course = course;
        this.amount = amount;
    }

    public void display() {
        System.out.println("\n----- RECEIPT -----");
        System.out.println("Student: " + student.getName());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Amount Paid: ₹" + amount);
        System.out.println("-------------------\n");
    }
}