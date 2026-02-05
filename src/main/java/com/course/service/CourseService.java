package com.course.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.course.entity.Course;

@Service
public interface CourseService 
{
	List<Course> getAllCourse();
	
	String saveCourse(String title, String description);

	String updateCourse(Long id, String title, String description);

	String deleteCourse(Long id);
}
