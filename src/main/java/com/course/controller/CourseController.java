package com.course.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.course.entity.Course;
import com.course.service.CourseService;

@RestController
@RequestMapping("/course")
@CrossOrigin
public class CourseController 
{
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/getall")
	public List<Course> getAll()
	{
		System.out.println("Inside Get All Controller");
		return courseService.getAllCourse();
	}

	@RequestMapping(value="/add",method=RequestMethod.POST)
	public String addCourse(@RequestParam("title")String title, @RequestParam("description")String description) 
	{
		System.out.println("Inside Add Course Controller");
		return courseService.saveCourse(title, description);
	}

	@PutMapping("/update")
	public String updateCourse(@RequestParam("id")Long id, @RequestParam("title")String title, @RequestParam("description")String description)
	{
		System.out.println("Inside Update Course Controller");
		return courseService.updateCourse(id, title,description);
	}
	
	@DeleteMapping("/delete")
	public String deleteCourse(@RequestParam("id")Long id)
	{
		System.out.println("Inside Delete Course Controller");
		return courseService.deleteCourse(id);
	}
}
