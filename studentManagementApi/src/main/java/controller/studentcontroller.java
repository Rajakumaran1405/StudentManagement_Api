package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.student;


@RestController
@RequestMapping("/student")
public class studentcontroller {
	private List<student>students=new ArrayList<>();
	@PostMapping
	//add student
	public String addstudent(@RequestBody student student){
		students.add(student);
		return "student added successfully";
		
	}
	//get student By Id
	@GetMapping("/{id}")
	public Object getstudentbyid(@PathVariable int id) {
		for(student s:students) {
			if(s.getId()==id) {
				return s;
			}
		}
		return "student not found";
		
	}
	//update student
	@PutMapping("/{id}")
	public String updatestudent(@PathVariable int id,@RequestBody student student) {
		for(student s:students){
			if(s.getId()==id) {
				s.setName(student.getName());
				s.setCourse(student.getCourse());
				return "student updated successfully";
			}
				}
		return "student not found";
	}
	//delete student
	@DeleteMapping("/{id}")
	public String deletestudent(@PathVariable int id) {
		for(student s:students) {
			if(s.getId()==id) {
				students.remove(s);
				return "student deleted successfully";
			}
		}
		return "student not found";
	}
	

}
