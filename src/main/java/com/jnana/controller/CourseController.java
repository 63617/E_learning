package com.jnana.controller;
import com.jnana.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class CourseController {
@Autowired
private CourseRepository repo;

@GetMapping("/")
public String home(Model model){
model.addAttribute("courses", repo.findAll());
return "courses";
}

@GetMapping("/course/{id}")
public String details(@PathVariable Long id, Model model){
model.addAttribute("course", repo.findById(id).orElse(null));
return "details";
}
}