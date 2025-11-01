package courseenrollment;

public class Student {
	 private String name;
	    private String email;

	    public Student(String name, String email) {
	        this.name = name;
	        this.email = email;
	    }

	    public String getName() { return name; }
	    public String getEmail() { return email; }

	    public double getPayableFee(Course c) {
	        return c.getFee(); // No discount for regular students
	    }

	    @Override
	    public String toString() {
	        return name + " (" + email + ")";
	    }
	}


