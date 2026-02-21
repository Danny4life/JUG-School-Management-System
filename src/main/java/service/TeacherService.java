package service;

import model.entity.Course;
import model.entity.Teacher;

public interface TeacherService {

    void teachCourse(Teacher teacher, Course course);
}
