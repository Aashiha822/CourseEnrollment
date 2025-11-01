package courseenrollment;

public class Enrollment {
	 private Student student;
	    private Course course;
	    private boolean isPaid;

	    public Enrollment(Student student, Course course) {
	        this.student = student;
	        this.course = course;
	        this.isPaid = false;
	    }

	    public Student getStudent() { return student; }
	    public Course getCourse() { return course; }
	    public boolean isPaid() { return isPaid; }
	    public void setPaid(boolean paid) { isPaid = paid; }
	}

