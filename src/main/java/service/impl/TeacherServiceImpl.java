package service.impl;

import model.entity.Course;
import model.entity.Teacher;
import service.TeacherService;

public class TeacherServiceImpl implements TeacherService {


    @Override
    public void teachCourse(Teacher teacher, Course course) {

        System.out.println("FullName : " + teacher.getFullName() + "\n" + "Gender : " + teacher.getGender() + "\n"
                            + "Age : " + teacher.getAge() + "\n" + "Course Taught : " + course.getCourseOffer());

    }
}
