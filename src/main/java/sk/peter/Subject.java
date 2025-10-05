package sk.peter;

import java.util.ArrayList;
import java.util.List;

public class Subject {

    private String name;
    private Teacher teacher;
    private List<Integer> grades = new ArrayList<>();

    public Subject(String name, Teacher teacher) {
        this.name = name;
        this.teacher = teacher;
        this.teacher.addSubject(this);
    }

    public void addGrades(List<Integer> grades){
        this.grades.addAll(grades);
    }

    public List<Integer> getGrades() {
        return grades;
    }

    @Override
    public String toString() {
        return name;
    }

    public void printSubjectAndGrades(){
        System.out.println("Subject: " + this.name + " Teacher: " + this.teacher + " Grades: " + grades );
    }

    public Double calculateAVG(){
        double avg = this.grades.stream().mapToInt(n -> n).average().getAsDouble();
        return avg;
    }
}
