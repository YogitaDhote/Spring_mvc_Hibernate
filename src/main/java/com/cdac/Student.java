package com.cdac;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sid;

    private String name;

    private String email;

    private String course;

    private String gender;

    
    
    public Student() {
		super();
	}

	public Student(int sid, String name, String email, String course, String gender) {
		super();
		this.sid = sid;
		this.name = name;
		this.email = email;
		this.course = course;
		this.gender = gender;
	}
    
	public Student(String name, String email, String course, String gender) {
		super();
		this.name = name;
		this.email = email;
		this.course = course;
		this.gender = gender;
	}

	public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

}
