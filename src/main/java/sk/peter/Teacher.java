package sk.peter;

import java.util.ArrayList;
import java.util.List;

public class Teacher {
    private String name;
    private final List<Subject> subjects = new ArrayList<>();

    public Teacher(String name){
        this.name = name;
    }

    public void addSubject(Subject subject){
        this.subjects.add(subject);
    }

    @Override
    public String toString() {
        return name;
    }

    public void printSubject(){
        System.out.println("Name " + name + " subjects: " + subjects);
    }
}
