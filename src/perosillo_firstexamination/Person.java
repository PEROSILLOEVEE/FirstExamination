/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perosillo_firstexamination;
import java.util.ArrayList;
import java.util.Scanner;

public class Person {
    protected String fullName;
    protected String address;
    protected String gender;

    public Person(String fullName, String address, String gender) {
        this.fullName = fullName;
        this.address = address;
        this.gender = gender;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }
}
