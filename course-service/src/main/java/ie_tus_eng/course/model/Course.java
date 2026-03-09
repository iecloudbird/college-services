package ie_tus_eng.course.model;

import jakarta.persistence.*;

@Entity
@Table(name="Courses")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long courseId;
	
	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false)
	private String code;

	public Course() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Course(Long courseId, String name, String code) {
		super();
		this.courseId = courseId;
		this.name = name;
		this.code = code;
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", name=" + name + ", code=" + code + "]";
	}
	
	
}
