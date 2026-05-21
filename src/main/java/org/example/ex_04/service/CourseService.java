package org.example.ex_04.service;

import org.example.ex_04.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourse(Long id){

        throw new ResourceNotFoundException(
                "Không tìm thấy khóa học id = " + id
        );
    }

}