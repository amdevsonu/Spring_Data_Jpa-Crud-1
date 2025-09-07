package com.example.demo;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="STUDENT_TBL")
public class Student {	
	public Student() {
		
	}
	public Student(Integer id, String name, Long rank, String gender, String activeSW) {    //parameterized constructor to initialize the value
		super();
		this.id = id;
		this.name = name;
		this.rank = rank;
		this.gender = gender;
		this.activeSW = activeSW;
	}
	@Id
	@Column(name="Std_id")
	private Integer id;
	
	@Column(name="std_name")
	private String name;
	
	@Column(name="std_rank")
	private Long rank;

	@Column(name="std_gender")
	private String gender;
	
	//crete column for perform soft delete
	@Column(name="Active_sw")
	private String activeSW;
	
	//creating timestamp with date and time
	@CreationTimestamp
	@Column(name="created date")
	private LocalDateTime createDate;
	
	@UpdateTimestamp
	@Column(name="updated date")
	private LocalDateTime updateDate;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getRank() {
		return rank;
	}

	public void setRank(Long rank) {
		this.rank = rank;
	}
	
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getActiveSW() {
		return activeSW;
	}
	
	public void setActiveSW(String activeSW) {
		this.activeSW = activeSW;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", rank=" + rank + ", gender=" + gender + "]";
	}

	
}