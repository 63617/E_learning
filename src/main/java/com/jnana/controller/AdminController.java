package com.jnana.controller;
import com.jnana.entity.Course;
import com.jnana.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/admin")
public class AdminController {
@Autowired
private CourseRepository repo;

@GetMapping("/add")
public String addPage(Model model){
model.addAttribute("course", new Course());
return "add";
}

@PostMapping("/save")
public String save(Course c){
repo.save(c);
return "redirect:/";
}
}