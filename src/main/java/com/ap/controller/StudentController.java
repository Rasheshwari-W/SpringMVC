package com.ap.controller;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ap.model.Student;

import jakarta.validation.Valid;

@Controller
public class StudentController {
	@InitBinder
	public void initBinder(WebDataBinder dataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}

	@RequestMapping("/showStudentForm")
	public String showForm(Model theModel) {
		Student theStudent = new Student();
		theModel.addAttribute("student", theStudent);
		return "student-form";
	}

	@RequestMapping("/processStudentForm")
	public String processForm(
			@Valid @ModelAttribute("student") Student theStudent, BindingResult theBindingResult) {
		 System.out.println("theStudent: " + theStudent.getFirstName() + "" + theStudent.getLastName());
		
		if(theBindingResult.hasFieldErrors()) {
			return "student-form";
		}
		else {
			return "student-confirmation";
		}
	}
}