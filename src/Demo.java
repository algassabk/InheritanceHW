public class Demo {
    public static void main(String[] args) {
        School school = new School("Downtown Campus");

        Teacher t1 = new FullTimeInstructor("Alice", "Brown", 40.0, "Gold");
        ClassRoom c1 = new ClassRoom("1A", 1, t1);

        Student s1 = new Student("Bob", "Lee", 1);
        Student s2 = new Student("Sara", "Ali", 1);

        c1.addStudent(s1);
        c1.addStudent(s2);

        school.addClassRoom(c1);

        System.out.println(school);
        System.out.println(c1);
        t1.teach("Math");
        s1.learn();
        s2.learn();
    }
}
