package model.entity;

import enums.Gender;
import model.baseClass.Person;

public class Applicants extends Person {

    public Applicants(String fullName, int age, Gender gender) {
        super(fullName, age, gender);
    }
}
