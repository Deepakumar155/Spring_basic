package org.example;

public class Student {
    private int age;
    private int rno;
    private Writer writer;

    public Student(Writer writer, int rno, int age) {
        System.out.println("para");
        this.writer = writer;
        this.rno = rno;
        this.age = age;
    }
    public Student(){

    }

    public void setWriter(Writer writer) {
        this.writer = writer;
    }

    public void writeExam(){

        writer.write();
    }



}
