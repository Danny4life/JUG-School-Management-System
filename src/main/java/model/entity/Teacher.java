package model.entity;

import enums.Gender;
import model.baseClass.Person;

public class Teacher extends Person{

    public Teacher(String fullName, int age, Gender gender) {
        super(fullName, age, gender);
    }

}
