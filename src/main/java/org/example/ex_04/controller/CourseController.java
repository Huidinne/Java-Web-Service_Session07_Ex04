package org.example.ex_04.controller;

import org.example.ex_04.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/{id}")
    public String getCourse(
            @PathVariable Long id
    ){
        return courseService.getCourse(id);
    }

}
