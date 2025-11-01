package courseenrollment;

public class Course {
	private String courseId;
    private String courseName;
    private double fee;
    private int capacity;

    public Course(String courseId, String courseName, double fee, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.fee = fee;
        this.capacity = capacity;
    }

    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public double getFee() { return fee; }
    public int getCapacity() { return capacity; }

    public void setCapacity(int capacity) { this.capacity = capacity; }

    public void reduceCapacity() {
        if (capacity > 0) capacity--;
    }

    @Override
    public String toString() {
        return courseId + " - " + courseName + " | Fee: ₹" + fee + " | Seats left: " + capacity;
    }
}


