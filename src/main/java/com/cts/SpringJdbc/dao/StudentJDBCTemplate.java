package com.cts.SpringJdbc.dao;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;

import com.cts.SpringJdbc.model.Student;

import com.cts.SpringJdbc.mapper.*;

public class StudentJDBCTemplate implements StudentDao{
	
	   private DataSource dataSource;
	   
	   private JdbcTemplate jdbcTemplateObject;
	
	

	@Override
	public void setDataSource(DataSource ds) {
		
		this.dataSource=ds;
		this.jdbcTemplateObject = new JdbcTemplate(dataSource);
		// TODO Auto-generated method stub
		
	}

	 // create and persist a new student   
	   public void create(String name, Integer age) {
		   
	      String SQL = "insert into Student (name, age) values (?, ?)";
	      
	      jdbcTemplateObject.update( SQL, name, age);
	      System.out.println("Created Record Name = " + name + " Age = " + age);
	      return;
	   }
	   
	   // get list of all students
	   public List<Student> listStudents() {
	      String SQL = "select * from Student";
	      List <Student> students = jdbcTemplateObject.query(SQL, new StudentMapper());
	      return students;
	   }

	 

}
