public class Student extends Person implements IStudentRole {
    private int currentGrade;

    public Student(String firstName, String lastName, int currentGrade) {
        super(firstName, lastName);
        this.currentGrade = currentGrade;
    }

    public int getCurrentGrade() {
        return currentGrade;
    }

    @Override
    public void learn() {
        System.out.println(getFullName() + " is learning in grade " + currentGrade + ".");
    }

    @Override
    public String toString() {
        return "Student{name=" + getFullName() + ", grade=" + currentGrade + "}";
    }
}
