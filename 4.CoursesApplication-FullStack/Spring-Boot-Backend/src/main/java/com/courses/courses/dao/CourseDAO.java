package com.courses.courses.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.courses.courses.entities.Course;

public interface CourseDAO extends JpaRepository<Course, Long>{

}
