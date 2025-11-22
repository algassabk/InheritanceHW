public class FullTimeInstructor extends Teacher {
    private String benefitLevel;

    public FullTimeInstructor(String firstName, String lastName, double salaryRate, String benefitLevel) {
        super(firstName, lastName, salaryRate);
        this.benefitLevel = benefitLevel;
    }

    @Override
    public String toString() {
        return "FullTimeInstructor{name=" + getFullName() +
                ", salaryRate=" + salaryRate +
                ", benefitLevel=" + benefitLevel + "}";
    }
}
