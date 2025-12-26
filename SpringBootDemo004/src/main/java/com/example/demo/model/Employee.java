package com.example.demo.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Entity
@Table(name = "my_employee")   // ✅ EXACT table name
public class Employee {

    @Id
    private int id;

    @Column(name = "username") // ✅ EXACT column name
    private String name;

    private int age;

    private int salary;

    @Column(name = "designation") // ✅ EXACT column name
    private String desig;

	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the age
	 */
	public int getAge() {
		return age;
	}

	/**
	 * @param age the age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * @return the salary
	 */
	public int getSalary() {
		return salary;
	}

	/**
	 * @param salary the salary to set
	 */
	public void setSalary(int salary) {
		this.salary = salary;
	}

	/**
	 * @return the desig
	 */
	public String getDesig() {
		return desig;
	}

	/**
	 * @param desig the desig to set
	 */
	public void setDesig(String desig) {
		this.desig = desig;
	}

    // getters & setters
    
}

/*
 * // model --> Bean Class--> Encupulated class --> POJO(Plane old java Obj)
 * 
 * @Entity // this is table name as a CLASS name
 * 
 * @Table(name="MyEmployee") // we can change the table name also
 * 
 * @Setter
 * 
 * @Getter
 * 
 * @AllArgsConstructor
 * 
 * @NoArgsConstructor
 * 
 * @ToString
 * 
 * @EqualsAndHashCode public class Employee {
 * 
 * @Id // primary key private int id;
 * 
 * @Column(name="Username") // we can change the colume name also private String
 * name;
 * 
 * private int age ; private int salary;
 * 
 * @Column(name="Designation") private String desig;
 * 
 * public int getId() { return id; }
 * 
 * public void setId(int id) { this.id = id; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public int getAge() { return age; }
 * 
 * public void setAge(int age) { this.age = age; }
 * 
 * public int getSalary() { return salary; }
 * 
 * public void setSalary(int salary) { this.salary = salary; }
 * 
 * public String getDesig() { return desig; }
 * 
 * public void setDesig(String desig) { this.desig = desig; }
 * 
 * // 70 lines -- that we can replace with help of LOMBOK }
 */