/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perosillo_firstexamination;

/**
 *
 * @author chita
 */
class Student extends Person {
    private AcademicRecord record;

    public Student(String fullName, String address, String gender, int gradeLevel, double gwa) {
        super(fullName, address, gender);
        this.record = new AcademicRecord(gradeLevel, gwa);
    }

    public AcademicRecord getRecord() {
        return record;
    }

    public void displayInfo() {
        System.out.println("Full Name: " + getFullName());
        System.out.println("Address: " + getAddress());
        System.out.println("Grade Level: " + record.getGradeLevel());
        System.out.println("Gender: " + getGender());
        System.out.println("GWA: " + record.getGwa() + "%");
        System.out.println("Remarks: " + record.getRemarks());
        System.out.println("-----------------------------");
    }
}