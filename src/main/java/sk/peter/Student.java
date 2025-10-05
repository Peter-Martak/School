package sk.peter;


import java.util.*;
import java.util.stream.Collectors;

public class Student {
    private String name;
    private Map<Subject, List<Integer>> gradesFromSubject = new HashMap<>();
    private Clazz clazz;


    //Constructor
    public Student(String name) {
        this.name = name;
    }

    public void addSubjectsAndGrades(List<Subject> subjects){
        Random random = new Random();
        while (this.gradesFromSubject.size() < 3){
            int i = random.nextInt(subjects.size());
            Subject subject = subjects.get(i);
            List<Integer> grades = new ArrayList<>();
            for (int j = 0; j < 4; j++ ){
                int grade = random.nextInt(5)+1;
                grades.add(grade);
            }

            //add grades to subject
            subject.addGrades(grades);

            this.gradesFromSubject.put(subject,grades);
        }
    }

    public void setClazz(Clazz clazz) {
        this.clazz = clazz;
    }

    public Clazz getClazz() {
        return clazz;
    }

    public String getName() {
        return name;
    }

    public Map<Subject, List<Integer>> getGradesFromSubject() {
        return gradesFromSubject;
    }

    public double calculateAVG(){
        List<Integer> grades = this.getGradesFromSubject().values().stream().flatMap(List::stream).toList();
        double avg = grades.stream().mapToInt(n -> n).average().getAsDouble();
        return avg;
        }

    @Override
    public String toString() {
        return name;
    }

    public void printStudent(){
        System.out.println("Student " + this.name + ":");
        this.gradesFromSubject.forEach((key, value) -> System.out.println(key + " " + value));
        System.out.println();
    }
}
