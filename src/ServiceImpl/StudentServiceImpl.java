package ServiceImpl;

import DataBaza.DataBaza;
import Models.Group;
import Models.Lesson;
import Models.Student;
import Service.StudentService;

import java.util.List;
import java.util.Set;

public class StudentServiceImpl implements StudentService {
    @Override
    public boolean addStudentsToGroup(String groupName, Student student) {
        Group group = null;
        for (Group g : DataBaza.groups) {
            if (g.getName().equalsIgnoreCase(groupName)) {
                g.getStudents().add(student);
                DataBaza.students.add(student);
                group = g;
                break;
            }
        }
        if (group == null) {
            throw new RuntimeException("Группа '" + groupName + "' не найдена!");
        }
        return group.getStudents().add(student);
    }




    @Override
    public Student updateStudent(long id, Student student) {
        for(int i = 0; i < DataBaza.students.size();i++){
            if(DataBaza.students.get(i).getId()==id){
                DataBaza.students.set(i,student);
                return student;
            }
        }

        return null;
    }

    @Override
    public Student getStudentByEmail(String email) {
        for(Group g : DataBaza.groups){
            for(Student s : g.getStudents()){
                if(s.getEmail().equalsIgnoreCase(email)){
                    return s;
                }
            }
        }
        return null;
    }

    @Override
    public Student findStudentByName(String name) {
        for (Student s : DataBaza.students){
            if(s.getName().equalsIgnoreCase(name) || s.getName().toLowerCase().contains(name.toLowerCase())){
                return s;
            }
        }
        return null;
    }

    @Override
    public Set<Student> getStudentByGroupName(String groupName) {
        for(Group g : DataBaza.groups){
            if(g.getName().equalsIgnoreCase(groupName))
                return g.getStudents();
        }
        return null;
    }

    @Override
    public List<Lesson> getAllStudentsLessons(String email) {
        for (Group g : DataBaza.groups){
            for (Student student : g.getStudents()){
                if(student.getEmail().equalsIgnoreCase(email)){
                    return g.getLessons();
                }
            }
        }
        System.out.println("Студент не найден!");
        return null;
    }

    @Override
    public Student deleteStudent(String email) {
        boolean delete = DataBaza.students.removeIf(student -> student.getEmail().equalsIgnoreCase(email));
        if(delete){
            System.out.println("Студент с email "+ email + " удалён!");
        }else {
            System.out.println("Студент с таким не найден");
        }
        return null;
    }
}