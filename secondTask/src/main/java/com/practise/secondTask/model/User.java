package com.practise.secondTask.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.List;
@Entity(name = "userdetails")
public class User {

    private String name;
    @Id
    private int rollno;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;
//    @Column(name = "Courses")
    private String courses;
//    @Autowired
    @Embedded
    private Address address;

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }


    public String getCourses() {
        return courses;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", rollno=" + rollno +
                ", dob=" + dob +
                ", courses='" + courses + '\'' +
                ", address=" + address +
                '}';
    }
}
