package org.example;

public class App {
    public static void main(String[] args){
//dependency injection
        //        Student s=new Student();
//        Course course=new DSA();
//        s.setCourse(course);
//        s.study();
        //constructor injection
//        Student s=new Student(new JavaFullStack());
//        s.study();
        //field injection
        Student s=new Student();
        s.course=new DSA();
        s.study();
    }
}
