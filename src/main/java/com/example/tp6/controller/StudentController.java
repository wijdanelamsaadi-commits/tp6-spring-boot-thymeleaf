package com.example.tp6.controller;

import com.example.tp6.entity.Student;
import com.example.tp6.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping
	public String listStudents(Model model) {
		model.addAttribute("students", studentService.findAll());
		return "students/list";
	}

	@GetMapping("/new")
	public String showCreateForm(Model model) {
		model.addAttribute("student", new Student());
		model.addAttribute("pageTitle", "Add Student");
		return "students/form";
	}

	@PostMapping
	public String saveStudent(
			@Valid @ModelAttribute("student") Student student,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes
	) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("pageTitle", student.getId() == null ? "Add Student" : "Edit Student");
			return "students/form";
		}
		studentService.save(student);
		redirectAttributes.addFlashAttribute("message", "Student saved successfully");
		return "redirect:/students";
	}

	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
		model.addAttribute("student", studentService.findById(id));
		model.addAttribute("pageTitle", "Edit Student");
		return "students/form";
	}

	@PostMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
		studentService.deleteById(id);
		redirectAttributes.addFlashAttribute("message", "Student deleted successfully");
		return "redirect:/students";
	}

	@GetMapping("/")
	public String redirectToList() {
		return "redirect:/students";
	}
}
