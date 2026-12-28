package day8;

public class student {
	private int studentId;
    private String studentName;
    private String department;
    private double marks;
    public student() {
        studentId = 0;
        studentName = "";
        department = "";
        marks = 0;
    }

    public student(int studentId, String studentName,
                   String department, double marks) {
        setStudentId(studentId);
        setStudentName(studentName);
        setDepartment(department);
        setMarks(marks);
    }
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public String getDepartment() {
        return department;
    }
    public double getMarks() {
        return marks;
    }
    public void setStudentId(int studentId) {
        if (studentId>0) {
            this.studentId=studentId;
        }
    }
    public void setStudentName(String studentName) {
        if (studentName!=null && !studentName.trim().isEmpty()) {
            this.studentName=studentName.trim();
        }
    }
    public void setDepartment(String department) {
        if (department!=null && !department.trim().isEmpty()) {
            this.department=department.trim();
        }
    }
    public void setMarks(double marks) {
        if (marks>=0 && marks<=100) {
            this.marks=marks;
        }
    }
    public void displayStudent() {
        System.out.println("Student ID: "+studentId);
        System.out.println("Student Name: "+studentName);
        System.out.println("Department: "+department);
        System.out.println("Marks: "+marks);

        if (isPassed()) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
    public boolean isPassed() {
        return marks>=40;
    }
}
