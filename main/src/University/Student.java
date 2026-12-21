
package university;

public class Student {

    // Private attributes
    private String studentId;
    private String fullName;
    private int age;
    private double gpa;
    private boolean enrolled;

    // Static attribute
    private static int totalStudents = 0;

    // No-argument constructor
    public Student() {
        this("S000", "Unknown Student", 18, 0.0, false);
    }

    // Parameterized constructor
    public Student(String studentId, String fullName,
                   int age, double gpa, boolean enrolled) {

        this.setStudentId(studentId);
        this.setFullName(fullName);
        this.setAge(age);
        this.setGpa(gpa);
        this.setEnrolled(enrolled);

        totalStudents++;
    }

    // Getters
    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean isEnrolled() {
        return enrolled;
    }

    // Setters with validation
    public void setStudentId(String studentId) {
        if (studentId != null && !studentId.trim().isEmpty()) {
            this.studentId = studentId;
        } else {
            this.studentId = "S000";
        }
    }

    public void setFullName(String fullName) {
        if (fullName != null && !fullName.trim().isEmpty()) {
            this.fullName = fullName;
        } else {
            this.fullName = "Unknown Student";
        }
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            this.age = 18;
        }
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            this.gpa = 0.0;
        }
    }

    public void setEnrolled(boolean enrolled) {
        this.enrolled = enrolled;
    }

    // Method 1: Returns academic status
    public String getAcademicStatus() {
        if (gpa >= 3.5) {
            return "Excellent";
        } else if (gpa >= 2.5) {
            return "Good";
        } else if (gpa >= 2.0) {
            return "Satisfactory";
        } else {
            return "Needs Improvement";
        }
    }

    // Method 2: Changes student GPA
    public void updateGpa(double newGpa) {
        this.setGpa(newGpa);
    }

    // Static method
    public static int getTotalStudents() {
        return totalStudents;
    }
}
