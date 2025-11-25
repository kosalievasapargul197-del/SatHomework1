package Service;

import Models.Lesson;

import java.util.List;


public interface LessonService {
    boolean addLessonToGroup(String groupName, Lesson lesson);
    Lesson getLessonByName (String name);
    List<Lesson> getLessonByGroupName (String groupName);
    Lesson deleteLesson (String lessonName);
}