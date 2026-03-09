package ie_tus_eng.course.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ie_tus_eng.course.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{
	
	Course findByCode(String code);
	
}

