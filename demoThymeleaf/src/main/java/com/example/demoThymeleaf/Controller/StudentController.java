package com.example.demoThymeleaf.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demoThymeleaf.Model.StudentEntity;
import com.example.demoThymeleaf.Service.StudentService;

@Controller
public class StudentController {
	@Autowired
	private StudentService service;
	@GetMapping("/")
	public String viewHomePage(Model model) {
		model.addAttribute("listStudents", service.getAllStudents());
		return "index";
	}
	@GetMapping("/showNewStudentForm")
	public String showNewStudentForm(Model model) {
		StudentEntity student = new StudentEntity();
		model.addAttribute("student", new StudentEntity());
		return "addStudent";
	}
	@PostMapping("/saveStudent")
	public String saveStudent(@ModelAttribute("student") StudentEntity student) {
		service.saveStudent(student);
		return "redirect:/";
	}
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormForUpdate(@PathVariable(value = "id")long id, Model model) {
		StudentEntity student = service.getStudentById(id);
		model.addAttribute("student", student);
		return "editstudent";
	}
	@GetMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable(value="id") long id) {
		service.deleteStudent(id);
		return "redirect:/";
	}
}