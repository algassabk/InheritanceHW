import java.util.ArrayList;
import java.util.List;

public class ClassRoom {
    private String className;
    private int gradeLevel;
    private Teacher teacher;
    private List<Student> studentList;

    public ClassRoom(String className, int gradeLevel, Teacher teacher) {
        this.className = className;
        this.gradeLevel = gradeLevel;
        this.teacher = teacher;
        this.studentList = new ArrayList<>();
    }

    public void addStudent(Student s) {
        studentList.add(s);
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    @Override
    public String toString() {
        return "ClassRoom{name=" + className +
                ", grade=" + gradeLevel +
                ", teacher=" + teacher +
                ", students=" + studentList.size() + "}";
    }
}
