
package university;

public class Enrollment {

    private String enrollmentId;
    private Student student;
    private Course course;
    private double grade;
    private boolean active;

    // No-argument constructor
    public Enrollment() {
        this("E000",
                new Student(),
                new Course(),
                0.0,
                false);
    }

    // Parameterized constructor
    public Enrollment(String enrollmentId, Student student,
                      Course course, double grade, boolean active) {

        this.setEnrollmentId(enrollmentId);
        this.setStudent(student);
        this.setCourse(course);
        this.setGrade(grade);
        this.setActive(active);
    }

    // Getters
    public String getEnrollmentId() {
        return enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public double getGrade() {
        return grade;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setEnrollmentId(String enrollmentId) {
        if (enrollmentId != null && !enrollmentId.trim().isEmpty()) {
            this.enrollmentId = enrollmentId;
        } else {
            this.enrollmentId = "E000";
        }
    }

    public void setStudent(Student student) {
        if (student != null) {
            this.student = student;
        } else {
            this.student = new Student();
        }
    }

    public void setCourse(Course course) {
        if (course != null) {
            this.course = course;
        } else {
            this.course = new Course();
        }
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            this.grade = 0.0;
        }
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Method 1: Returns final result
    public String calculateFinalResult() {
        if (grade >= 90) {
            return "A - Excellent";
        } else if (grade >= 80) {
            return "B - Very Good";
        } else if (grade >= 70) {
            return "C - Good";
        } else if (grade >= 60) {
            return "D - Satisfactory";
        } else {
            return "F - Failed";
        }
    }

    // Method 2: Checks whether student passed
    public boolean isPassed() {
        return grade >= 60;
    }

    // Method 3: Changes enrollment status
    public void cancelEnrollment() {
        this.setActive(false);
    }
}
