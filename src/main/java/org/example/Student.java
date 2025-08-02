package org.example;

public class Student {

//field injection
    public  Course course;
    // private Course course;
//setter injection
    public void setCourse() {
        this.course = course;
    }
//constructor injection
    public Student() {
    }

    public Student(Course course) {
        this.course = course;
    }

    public void study(){
        int start=course.enroll();
        if (start>=1){
            System.out.println("started");
        }else {
            System.out.println("failed");
        }
    }
}
