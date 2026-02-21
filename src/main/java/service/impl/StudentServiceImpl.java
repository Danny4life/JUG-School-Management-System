package service.impl;

import model.entity.Course;
import model.entity.Student;
import service.StudentService;

public class StudentServiceImpl implements StudentService {
    @Override
    public void takeCourse(Student student, Course course) {

        System.out.println("FullName : " + student.getFullName() + "\n" + "Gender : " + student.getGender() + "\n"
                + "Age : " + student.getAge() + "\n" + "Course Taught : " + course.getCourseOffer());

    }
}
