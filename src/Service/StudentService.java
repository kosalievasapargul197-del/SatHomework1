package Service;

import Models.Lesson;
import Models.Student;

import java.util.List;
import java.util.Set;

public interface StudentService {
    boolean addStudentsToGroup(String groupName,Student student);
    Student updateStudent(long id,Student student);
    Student getStudentByEmail(String email);
    Student findStudentByName(String name);
    Set<Student> getStudentByGroupName(String groupName);
    List<Lesson> getAllStudentsLessons(String email);
    Student deleteStudent(String email);

}
