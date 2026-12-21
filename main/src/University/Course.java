
package university;

public class Course {

    private String courseCode;
    private String courseName;
    private int credits;
    private double tuitionFee;
    private boolean available;

    // No-argument constructor
    public Course() {
        this("C000", "Unknown Course", 1, 0.0, false);
    }

    // Parameterized constructor
    public Course(String courseCode, String courseName,
                  int credits, double tuitionFee, boolean available) {

        this.setCourseCode(courseCode);
        this.setCourseName(courseName);
        this.setCredits(credits);
        this.setTuitionFee(tuitionFee);
        this.setAvailable(available);
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters
    public void setCourseCode(String courseCode) {
        if (courseCode != null && !courseCode.trim().isEmpty()) {
            this.courseCode = courseCode;
        } else {
            this.courseCode = "C000";
        }
    }

    public void setCourseName(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            this.courseName = courseName;
        } else {
            this.courseName = "Unknown Course";
        }
    }

    public void setCredits(int credits) {
        if (credits > 0 && credits <= 10) {
            this.credits = credits;
        } else {
            this.credits = 1;
        }
    }

    public void setTuitionFee(double tuitionFee) {
        if (tuitionFee >= 0) {
            this.tuitionFee = tuitionFee;
        } else {
            this.tuitionFee = 0.0;
        }
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Method 1: Calculates total course cost
    public double calculateCourseCost() {
        return credits * tuitionFee;
    }

    // Method 2: Changes course availability
    public void changeAvailability(boolean newStatus) {
        this.setAvailable(newStatus);
    }
}
