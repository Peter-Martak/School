package sk.peter;

import java.util.ArrayList;
import java.util.List;

public class Clazz {
    private String name;
    private Teacher teacher;
    private List<Student> students = new ArrayList<>();

    public Clazz(String name, Teacher teacher) {
        this.name = name;
        this.teacher = teacher;
    }

    public List<Student> getStudents() {
        return students;
    }


    public void addStudent(Student student){
        try {
            if (student.getClazz() != null){
                throw new Exception("Student: " + student.getName() + " has already clazz");
            }else {
                this.students.add(student);
                student.setClazz(this);
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void printClazz(){
        System.out.println(name + " Students: " + students);
    }

    @Override
    public String toString() {
        return "Clazz " + name;
    }
}
