package ie_tus_eng.course.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import ie_tus_eng.course.model.Course;
import ie_tus_eng.course.repository.CourseRepository;

@RestController
@RequestMapping("/courses")
public class CourseController {

	private final CourseRepository repository;
	
	public CourseController(CourseRepository repository) {
		this.repository = repository;
	}
	
	@GetMapping
	public List<Course> retrieveAllCourses(){
		return repository.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Course> retrieveOneCourse(@PathVariable long id){
		Optional<Course> course = repository.findById(id);
		
		if(course.isEmpty()) {
			System.out.println("Course not found in database");
			return ResponseEntity.notFound().build();
		}
		else {
			return ResponseEntity.ok(course.get());
		}
	}
	
	//POST - Create course
	@PostMapping
	public ResponseEntity<Course> createCourse(@RequestBody Course course){
		Course savedCourse = repository.save(course);
		
		//GET the URI of the created student
		URI location = ServletUriComponentsBuilder
							.fromCurrentRequest()				//gets the /student part of the URI
							.path("/{id}")						//add the 'id' part to the path
							.buildAndExpand(savedCourse.getCourseId()) //build and fill the actual id
							.toUri();							//convert to URI object
		return ResponseEntity.created(location).body(savedCourse);
	}
	
	//PUT - edit course
	@PutMapping("/{id}")
	public ResponseEntity<Course> editCourse(@PathVariable long id, @RequestBody Course course){
		Optional<Course> courseExisting = repository.findById(id);
		if(courseExisting.isPresent()) {
			course.setCourseId(id);
			Course updatedCourse = repository.save(course);
			return ResponseEntity.ok(updatedCourse);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	//DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCourse(@PathVariable long id){				
		
		if(repository.existsById(id)){
			repository.deleteById(id);
			return ResponseEntity.noContent().build(); //204 No Content
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	//DELETE ALL
	@DeleteMapping
	public ResponseEntity<Void> deleteAllCourses(){
		repository.deleteAll();
		return ResponseEntity.noContent().build(); //204 No Content
	}
}
