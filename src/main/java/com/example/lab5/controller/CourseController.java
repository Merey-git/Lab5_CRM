package com.example.lab5.controller;

import com.example.lab5.entity.Course;
import com.example.lab5.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("page", "courses");
        return "courses";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Course course) {
        courseService.saveCourse(course);
        return "redirect:/courses";
    }
}
