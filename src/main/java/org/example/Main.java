package org.example;


import CESDE.*;

public class Main {
    public static void main(String[] args) {

        School school1 = new School(1, "CESDE","Medellin");

        Teacher teacher1 = new Teacher(1, "Bernardo", "bernardo@mail.com");

        ClassRoom room1 = new ClassRoom(1,"aula 702",40, true);

        Course course1= new Course(1,"Backend 1", teacher1,room1,school1);

        Student student1 = new Student(1,"Carlos Andres","andres@mail.com",true);

        Registration resgistration1 = new Registration(1,student1,course1,true);

        System.out.println(school1);
        System.out.println(course1);
        System.out.println(resgistration1);

    }
}