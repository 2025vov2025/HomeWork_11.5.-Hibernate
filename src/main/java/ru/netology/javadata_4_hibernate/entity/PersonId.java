package ru.netology.javadata_4_hibernate.entity;

import java.io.Serializable;


public class PersonId implements Serializable {
    private String name;

    private String surname;

    private int age;


    public PersonId(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;

    }

}
