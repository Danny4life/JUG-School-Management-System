package service;

import model.entity.Course;
import model.entity.Student;

public interface StudentService {

    void takeCourse(Student student, Course course);
}
