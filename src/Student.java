public class Student extends User {

    private String studentID;
    private String department;
    private String level;

    /**
     * Default constructor
     */
    public Student() {
    }

    // Getters and Setters

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void submitRequest() {
        // TODO implement here
    }

    public void viewStatus() {
        // TODO implement here
    }
}