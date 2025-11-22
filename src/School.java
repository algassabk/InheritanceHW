import java.util.ArrayList;
import java.util.List;

public class School {
    private String campusName;
    private List<ClassRoom> classRooms;

    public School(String campusName) {
        this.campusName = campusName;
        this.classRooms = new ArrayList<>();
    }

    public void addClassRoom(ClassRoom room) {
        classRooms.add(room);
    }

    @Override
    public String toString() {
        return "School{campusName=" + campusName +
                ", classRooms=" + classRooms.size() + "}";
    }
}
