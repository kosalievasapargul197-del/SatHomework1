import Gender.Gender;
import Models.Group;
import Models.Lesson;
import Models.Student;
import Service.*;
import ServiceImpl.GroupServiceImpl;
import ServiceImpl.LessonServiceImpl;
import ServiceImpl.StudentServiceImpl;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GroupService groupService = new GroupServiceImpl();
        StudentService studentService = new StudentServiceImpl();
        LessonService lessonService = new LessonServiceImpl();
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.println("""
                    1.Add new group
                    2.Get group by name
                    3.Update group name
                    4.Get all groups
                    5.Add new student to group
                    6.Update students
                    7.Find student by name
                    8.Get all students by group name
                    9.Get all student's lesson
                    10.Delete student
                    11.Add new lesson to group
                    12.Get lesson by name
                    13.Get all lesson by group name
                    14.Delete lesson
                    15.Delete group
                    """);
            System.out.println("Your choice:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("Введите id группы ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите имя группы:");
                    String name = scanner.nextLine();
                    System.out.println("Введите описание группы:");
                    String description = scanner.nextLine();
                    Group g = new Group(id, name, description, new HashSet<>(), new ArrayList<>());
                    List<Group> groups = List.of(g);
                    groupService.addGroup(groups);
                    System.out.println("Группа добавлена!");
                    System.out.println(groups);
                }
                case 2 -> {
                    System.out.println("Введите имя гуппы которую вы хотите получить по имени:");
                    String name = scanner.nextLine();
                    System.out.println(groupService.getGroupByName(name));
                }
                case 3 -> {
                    System.out.println("Введите старое имя группы: ");
                    String oldName = scanner.nextLine();
                    System.out.println("Введите новое имя группы:");
                    String newName = scanner.nextLine();
                    Group g = groupService.updateGroupName(newName);
                    if (g == null) {
                        System.out.println("Старое имя группы " + oldName + " обнавлен на новый: " + newName);
                    } else {
                        System.out.println("Группа не найдена!");
                    }
                }
                case 4 -> {
                    System.out.println("Все группы:");
                    System.out.println(groupService.getAllGroups());
                }
                case 5 -> {
                    System.out.println("Введие имя группы в котрую хотите добавить студента:");
                    String groupName = scanner.nextLine();
                    System.out.println("Введите id студента:");
                    long stId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите имя студента:");
                    String stName = scanner.nextLine();
                    System.out.println("Введиете фамилию студента:");
                    String stLastName = scanner.nextLine();

                    Student student = null;
                    while (student == null) {
                        try {
                            System.out.println("Введите email:");
                            String stEmail = scanner.nextLine();
                            System.out.println("Введите пароль:");
                            String stPassword = scanner.nextLine();
                            System.out.println("Введите пол " + Arrays.toString(Gender.values()));
                            Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                            student = new Student(stId, stName, stLastName, stEmail, stPassword, gender);
                            studentService.addStudentsToGroup(groupName, student);
                            System.out.println("Студент успешно добавлен!");
                        } catch (RuntimeException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
                case 6 -> {
                    System.out.println("Введите email студента для обновления:");
                    String email = scanner.nextLine();

                    Student existingStudent = studentService.getStudentByEmail(email);
                    if (existingStudent == null) {
                        System.out.println("Студент с таким email не найден!");
                        break; // выходим из case
                    }

                    System.out.println("Введите новое имя студента:");
                    String stName = scanner.nextLine();
                    System.out.println("Введите новую фамилию студента:");
                    String stLastName = scanner.nextLine();

                    Student newSt = null;
                    while (newSt == null) {
                        try {
                            System.out.println("Введите новый пароль (7 символов):");
                            String stPassword = scanner.nextLine();
                            if (stPassword.length() < 7) {
                                System.out.println("Пароль должен состоять из 7 символов!");
                                continue;
                            }

                            System.out.println("Введите пол студента " + Arrays.toString(Gender.values()));
                            Gender gender1 = Gender.valueOf(scanner.nextLine().toUpperCase());

                            newSt = new Student(existingStudent.getId(), stName, stLastName, email, stPassword, gender1);
                            studentService.updateStudent(existingStudent.getId(), newSt);
                            System.out.println("Студент обновлён!");
                            System.out.println(newSt);

                        } catch (RuntimeException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                }
                case 7->{
                    System.out.println("Введите имя студента:");
                    String name = scanner.nextLine();
                    System.out.println(studentService.findStudentByName(name));
                }
                case 8 ->{
                    System.out.println("Введите имя группы:");
                    String groupName = scanner.nextLine();
                    System.out.println(studentService.getStudentByGroupName(groupName));
                }
                case 9 ->{
                    System.out.println("Введите email студента:");
                    String stEmail = scanner.nextLine();
                    System.out.println(studentService.getAllStudentsLessons(stEmail));
                }
                case 10->{
                    System.out.println("Введите email студента которого хотите удалить:");
                    String stEmail = scanner.nextLine();
                    System.out.println(studentService.deleteStudent(stEmail));
                }
                case 11->{
                    System.out.println("Введите имя группы:");
                    String grName = scanner.nextLine();
                    System.out.println("Введите название урока:");
                    String lsName = scanner.nextLine();
                    System.out.println("Введите описание задания:");
                    String description = scanner.nextLine();
                    Lesson lesson = new Lesson(grName,lsName,description);
                    System.out.println(lessonService.addLessonToGroup(grName,lesson));
                }
                case 12->{
                    System.out.println("Введите название урока:");
                    String lsName = scanner.nextLine();
                    System.out.println(lessonService.getLessonByName(lsName));
                }
                case 13->{
                    System.out.println("Введите имя группы:");
                    String grName = scanner.nextLine();
                    System.out.println(lessonService.getLessonByGroupName(grName));
                }
                case 14->{
                    System.out.println("Введите название урока:");
                    String lsName = scanner.nextLine();
                    System.out.println(lessonService.deleteLesson(lsName));
                }
                case 15 ->{
                    System.out.println("Введите имя группы:");
                    String grName = scanner.nextLine();
                    System.out.println(groupService.deleteGroup(grName));
                }


            }

        }
    }
}