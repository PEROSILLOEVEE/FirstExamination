/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perosillo_firstexamination;

/**
 *
 * @author chita
 */
public class AcademicRecord {
    private int gradeLevel;
    private double gwa; // percentage 0-100
    private String remarks;

    public AcademicRecord(int gradeLevel, double gwa) {
        this.gradeLevel = gradeLevel;
        this.gwa = gwa;
        this.remarks = (gwa >= 75.0) ? "PASSED" : "FAILED";
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    public double getGwa() {
        return gwa;
    }

    public String getRemarks() {
        return remarks;
    }
}