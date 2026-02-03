package com.cts.SpringJdbc.dao;

import java.util.List;

import javax.sql.DataSource;

import com.cts.SpringJdbc.model.Student;

public interface StudentDao {
	
    void setDataSource(DataSource ds);
    
    void create(String name, Integer age);
    
    List<Student> listStudents();
}