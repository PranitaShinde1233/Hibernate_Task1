package hiberNate_Task1;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Employee {
	
	@Id
	@GeneratedValue(strategy  = GenerationType.AUTO)
	private int id;
	private String name;
	private String profile;
	private String email;
	private double salary;
	private int age;
	private int experience;
	private LocalDateTime dateOfcreation;
	private LocalDateTime dateOfmodification;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getExperience() {
		return experience;
	}
	public void setExperience(int experience) {
		this.experience = experience;
	}
	public LocalDateTime getDateOfcreation() {
		return dateOfcreation;
	}
	public void setDateOfcreation(LocalDateTime dateOfcreation) {
		this.dateOfcreation = dateOfcreation;
	}
	public LocalDateTime getDateOfmodification() {
		return dateOfmodification;
	}
	public void setDateOfmodification(LocalDateTime dateOfmodification) {
		this.dateOfmodification = dateOfmodification;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", profile=" + profile + ", email=" + email + ", salary="
				+ salary + ", age=" + age + ", experience=" + experience + ", dateOfcreation=" + dateOfcreation
				+ ", dateOfmodification=" + dateOfmodification + "]";
	}
	

}
