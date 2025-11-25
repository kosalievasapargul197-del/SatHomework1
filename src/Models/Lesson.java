package Models;

public class Lesson {
    private String groupName;
    private String lessonName;
    private String LessonDescription;

    public Lesson(String groupName, String lessonName, String lessonDescription) {
        this.groupName = groupName;
        this.lessonName = lessonName;
        LessonDescription = lessonDescription;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getLessonName() {
        return lessonName;
    }

    public void setLessonName(String lessonName) {
        this.lessonName = lessonName;
    }

    public String getLessonDescription() {
        return LessonDescription;
    }

    public void setLessonDescription(String lessonDescription) {
        LessonDescription = lessonDescription;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "groupName='" + groupName + '\'' +
                ", lessonName='" + lessonName + '\'' +
                ", LessonDescription='" + LessonDescription + '\'' +
                '}';
    }
}
