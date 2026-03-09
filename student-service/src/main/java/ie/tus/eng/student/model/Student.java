package ie.tus.eng.student.model;

import java.time.LocalDate;


import jakarta.persistence.*;
@Entity
@Table(name="Students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long studentId;
	
	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false)
	private LocalDate birthDate;
	
	@Column(nullable=false)
	private Long courseId;

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(Long studentId, String name, LocalDate birthDate, Long courseId) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.birthDate = birthDate;
		this.courseId = courseId;
	}

	public Long getStudentId() {
		return studentId;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", name=" + name + ", birthDate=" + birthDate + ", courseId="
				+ courseId + "]";
	}
	
	
	
}
