package model.entity;

import enums.Gender;
import model.baseClass.Person;

public class Student extends Person {

    public Student(String fullName, int age, Gender gender) {
        super(fullName, age, gender);
    }
}
