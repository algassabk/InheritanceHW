public class Teacher extends Person implements ITeacherRole {
    protected double salaryRate;

    public Teacher(String firstName, String lastName, double salaryRate) {
        super(firstName, lastName);
        this.salaryRate = salaryRate;
    }

    @Override
    public void teach(String subject) {
        System.out.println(getFullName() + " is teaching " + subject + ".");
    }

    @Override
    public String toString() {
        return "Teacher{name=" + getFullName() + ", salaryRate=" + salaryRate + "}";
    }
}
