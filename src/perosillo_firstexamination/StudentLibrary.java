/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perosillo_firstexamination;

import java.util.ArrayList;
import java.util.List;

public class StudentLibrary {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public boolean removeStudentByName(String fullName) {
        return students.removeIf(s -> s.getFullName().equalsIgnoreCase(fullName));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public List<Student> findByName(String query) {
        List<Student> results = new ArrayList<>();
        String q = query.toLowerCase();
        for (Student s : students) {
            if (s.getFullName().toLowerCase().contains(q)) results.add(s);
        }
        return results;
    }

    public List<Student> filterByRemarks(String remarks) {
        List<Student> results = new ArrayList<>();
        String r = remarks.toUpperCase();
        for (Student s : students) {
            if (s.getRecord().getRemarks().equalsIgnoreCase(r)) results.add(s);
        }
        return results;
    }

    public int countByRemarks(String remarks) {
        int c = 0;
        String r = remarks.toUpperCase();
        for (Student s : students) {
            if (s.getRecord().getRemarks().equalsIgnoreCase(r)) c++;
        }
        return c;
    }
}
    

