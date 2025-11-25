package ServiceImpl;

import DataBaza.DataBaza;
import Models.Group;
import Models.Lesson;
import Service.LessonService;

import java.util.List;

public class LessonServiceImpl implements LessonService {
    @Override
    public boolean addLessonToGroup(String groupName, Lesson lesson) {
        for(Group g : DataBaza.groups){
            if(g.getName().equalsIgnoreCase(groupName)){
                g.getLessons().add(lesson);
                DataBaza.lessons.add(lesson);
                System.out.println("Урок добавлен в группу " + groupName);
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Lesson> getLessonByGroupName(String groupName) {
        for(Group g : DataBaza.groups){
            if(g.getName().equalsIgnoreCase(groupName))
                return g.getLessons();
        }
        System.out.println("Группа с именем " + groupName + " не найдено!");
        return null;
    }

    @Override
    public Lesson getLessonByName(String name) {
        for (Lesson l : DataBaza.lessons){
            if(l.getLessonName().equalsIgnoreCase(name) || l.getLessonName().toLowerCase().contains(name.toLowerCase())){
                return l;
            }
        }
        System.out.println("Урок с таким названием " + name + " нету");
        return null;
    }

    @Override
    public Lesson deleteLesson(String lessonName) {
        boolean delete = DataBaza.lessons.removeIf(lesson -> lesson.getLessonName().equalsIgnoreCase(lessonName));
        if(delete){
            System.out.println("Урок с именем " + lessonName + " удалено!");
        }else {
            System.out.println("Урок с таким именем не найдено!" );
        }
        return null;
    }
}