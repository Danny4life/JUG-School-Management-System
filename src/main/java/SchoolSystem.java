import enums.CourseOffer;
import enums.Gender;
import model.entity.Course;
import model.entity.Student;
import model.entity.Teacher;
import service.impl.TeacherServiceImpl;

public class SchoolSystem {

    public static void main(String[] args) {


        Teacher teacher1 = new Teacher("John Doe", 45, Gender.MALE);
        Teacher teacher2 = new Teacher("Jane Dally", 35, Gender.FEMALE);


        Student student1 = new Student("Kenneth Chidi", 17, Gender.MALE);
        Student student2 = new Student("Chinaza Nwachukwu  ", 18, Gender.FEMALE);


        Course course1 = new Course(CourseOffer.JAVA);
        Course course2 = new Course(CourseOffer.PYTHON);


        TeacherServiceImpl impl1 = new TeacherServiceImpl();
        TeacherServiceImpl impl2 = new TeacherServiceImpl();


        System.out.println("TEACHER 1 DATA");
        impl1.teachCourse(teacher1, course1);
        System.out.println("*****************************");

        System.out.println("TEACHER 2 DATA");
        impl1.teachCourse(teacher2, course2);
        System.out.println("*****************************");
    }
}
