package com.course.serviceImpl;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.course.entity.Course;
import com.course.repository.CourseRepository;
import com.course.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService
{
	@Autowired
	private CourseRepository courseRepository;

	@Override
	public List<Course> getAllCourse() 
	{
		List<Course> list = courseRepository.findAll();
		Collections.reverse(list);
		return list;
	}
	
	@Override
	public String saveCourse(String title, String description) 
	{
		Course course = new Course();
		course.setTitle(title);
		course.setDescription(description);
		
		courseRepository.save(course);
		
		return "Course Added";
	}

	@Override
	public String updateCourse(Long id, String title, String description) 
	{
		Course course = new Course();
		course.setId(id);
		course.setTitle(title);
		course.setDescription(description);
		courseRepository.save(course);
		return "Course Successfully Updated";
	}

	@Override
	public String deleteCourse(Long id) 
	{
		courseRepository.deleteById(id);
		return "Course Successfully Deleted";
	}

}
