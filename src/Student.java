class Student {

    private int studentId;
    private String firstName;
    private String lastName;
    private double gpa;

    public Student(int studentId, String firstName, String lastName, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "\n---------------------------------\n" +
               "ID: " + studentId + "\n" +
               "Name: " + firstName + " " + lastName + "\n" +
               "GPA: " + gpa + "\n" +
               "---------------------------------";
    }
}