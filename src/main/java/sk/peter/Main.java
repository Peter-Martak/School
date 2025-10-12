package sk.peter;

import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {

        //Create students
        Student peto = new Student("Peto");
        Student jozo = new Student("Jozo");
        Student fero = new Student("Fero");
        Student mirka = new Student("Mirka");
        Student ada = new Student("Ada");
        Student miro = new Student("Miro");
        Student kika = new Student("Kika");
        Student lucia = new Student("Lucia");
        Student mato = new Student("Mato");
        Student martin = new Student("Martin");
        Student zdeno = new Student("Zdeno");
        Student ika = new Student("Ika");

        //Create list of students
        List<Student> students = new ArrayList<>();
        Collections.addAll(students, peto, jozo, fero, mirka, ada, miro, kika, lucia, mato, martin, zdeno, ika);

        //Create Teachers
        Teacher teacher1 = new Teacher("Teacher-1");
        Teacher teacher2 = new Teacher("Teacher-2");
        Teacher teacher3 = new Teacher("Teacher-3");

        //Create subjects and add subjects to teacher
        Subject math = new Subject("Math", teacher1);
        Subject physis = new Subject("Physis", teacher2);
        Subject history = new Subject("History", teacher3);
        Subject science = new Subject("Science", teacher1);
        Subject it = new Subject("IT", teacher3);

        List<Subject> subjects = new ArrayList<>();
        Collections.addAll(subjects, math, physis, history, science, it);

        //add grades to student subjects
        students.forEach(student -> student.addSubjectsAndGrades(subjects));

        students.forEach(Student::printStudent);

        //Create clazz
        Clazz clazzA = new Clazz("Clazz A", teacher1);
        clazzA.addStudent(peto);
        clazzA.addStudent(jozo);
        clazzA.addStudent(fero);
        clazzA.addStudent(mirka);
        Clazz clazzB = new Clazz("Clazz B", teacher2);
        clazzB.addStudent(ada);
        clazzB.addStudent(miro);
        clazzB.addStudent(kika);
        clazzB.addStudent(lucia);
        Clazz clazzC = new Clazz("Clazz C", teacher3);
        clazzC.addStudent(mato);
        clazzC.addStudent(martin);
        clazzC.addStudent(zdeno);
        clazzC.addStudent(ika);

        List<Clazz> clazzes = new ArrayList<>();
        Collections.addAll(clazzes, clazzA, clazzB, clazzC);

        sortStudentsByGrades(students);
        System.out.println();
        sortSubjects(subjects);
        System.out.println();
        sortClazz(clazzes);
    }

    //sort students by average grades
    public static void sortStudentsByGrades(List<Student> students) {
        System.out.println("Sort student by average grade");

        //Create map with Stream
        Map<Student, Double> avgGrades = students.stream()
                                                    .collect(Collectors.toMap(student -> student,
                                                            Student::calculateAVG));

        Map<Student, Double> sorted = avgGrades.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        sorted.entrySet().
                forEach(entry -> System.out.println(entry.getKey() + " - " +
                        String.format("%.2f", entry.getValue())));
    }

    //sorted subjects by average grade
    public static void sortSubjects(List<Subject> subjects){
        System.out.println("Sort subject by average grade");
        Map<Subject, Double> subjectAvg = subjects.stream()
                                                    .collect(Collectors.toMap(subject -> subject,           //KEY IN MAP
                                                            Subject::calculateAVG));                        //VALUE IN MAP

        Map<Subject, Double> sorted = subjectAvg.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        sorted.entrySet().
                forEach(entry -> System.out.println(entry.getKey() + " " +
                        String.format("%.2f", entry.getValue())));
    }

    //sorted clazz by average grade
    public static void sortClazz(List<Clazz> clazzes){
        System.out.println("Sort clazz by average grade");

        //Create Map with Stream
        Map<Clazz, Double> clazzAVG =
                clazzes.stream().collect(Collectors.toMap(clazz -> clazz,                            //Key in MAP
                                                            clazz -> clazz                          //VALUE in MAP
                                                                    .getStudents()
                                                                    .stream()
                                                                    .flatMap(student -> student
                                                                            .getGradesFromSubject()
                                                                            .values()
                                                                            .stream())
                                                                    .flatMap(List::stream)
                                                                    .mapToInt(n -> n)
                                                                    .average()
                                                                    .getAsDouble()));

        Map<Clazz, Double> sorted = clazzAVG.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        sorted.entrySet().
                forEach(entry -> System.out.println(entry.getKey() + " " +
                        String.format("%.2f", entry.getValue())));

    }
}

//sort students by average grades
    /*public static void sortStudentsByGrades(List<Student> students) {
        System.out.println("Sort student by average grade");
        Map<Student, Double> avgGrades = new HashMap<>();
        for (Student student : students) {
            double avg = student.calculateAVG();
            avgGrades.put(student, avg);
        }
        Map<Student, Double> sorted = avgGrades.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        sorted.entrySet().
                forEach(entry -> System.out.println(entry.getKey() + " - " +
                        String.format("%.2f", entry.getValue())));
    }*/

//sorted subjects by average grade
/*public static void sortSubjects(List<Subject> subjects){
    System.out.println("Sort subject by average grade");
    Map<Subject, Double> subjectAvg = new HashMap<>();
    for (Subject subject : subjects){
        double avg = subject.calculateAVG();
        subjectAvg.put(subject, avg);
    }

    Map<Subject, Double> sorted = subjectAvg.entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    Map.Entry::getValue,
                    (e1, e2) -> e1,
                    LinkedHashMap::new
            ));

    sorted.entrySet().
            forEach(entry -> System.out.println(entry.getKey() + " " +
                    String.format("%.2f", entry.getValue())));
}*/

//sorted clazz by average grade
/*public static void sortClazz(List<Clazz> clazzes){
    System.out.println("Sort clazz by average grade");
    Map<Clazz, Double> clazzAVG = new HashMap<>();
    for (Clazz clazz : clazzes){
        List<Integer> grades = new ArrayList<>();
        for (Student student : clazz.getStudents()){
            grades.addAll(student.getGradesFromSubject().values().stream().flatMap(List::stream).toList());
        }
        double avg = grades.stream().mapToInt(n -> n).average().getAsDouble();
        clazzAVG.put(clazz, avg);
    }

    Map<Clazz, Double> sorted = clazzAVG.entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    Map.Entry::getValue,
                    (e1, e2) -> e1,
                    LinkedHashMap::new
            ));

    sorted.entrySet().
            forEach(entry -> System.out.println(entry.getKey() + " " +
                    String.format("%.2f", entry.getValue())));

}*/


