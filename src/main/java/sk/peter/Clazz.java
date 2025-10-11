package sk.peter;

import java.util.ArrayList;
import java.util.List;

public class Clazz {
    private String name;
    private Teacher teacher;
    private List<Student> students = new ArrayList<>();

    public Clazz(String name, Teacher teacher) throws Exception {
        this.name = name;
        if(teacher.getClazz() != null){
            throw new Exception("Teacher " + teacher.getName() + " has already clazz");
        }else {
            teacher.setClazz(this);
        }
    }

    public List<Student> getStudents() {
        return students;
    }


    public void addStudent(Student student) throws Exception {
            if (student.getClazz() != null){
                throw new Exception("Student: " + student.getName() + " has already clazz");
            }else {
                this.students.add(student);
                student.setClazz(this);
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
