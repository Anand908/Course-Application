package com.course.repository;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.course.entity.Course;

@Repository
@Transactional
public interface CourseRepository extends JpaRepository<Course, Long>  {

}
