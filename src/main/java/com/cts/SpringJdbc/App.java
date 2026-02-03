package com.cts.SpringJdbc;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.cts.SpringJdbc.dao.StudentJDBCTemplate;
import com.cts.SpringJdbc.model.Student;

/**
 * Hello world!
 *
 */
public class App {
	   public static void main(String[] args) {

	      // Create the application context by reading Beans.xml   
	      ApplicationContext context = new ClassPathXmlApplicationContext("Bean.xml");

	      // Create the JDBCTemplate instance from spring context
	      StudentJDBCTemplate studentJDBCTemplate = (StudentJDBCTemplate)
	         context.getBean("studentJDBCTemplate");
	      
		  // create and persist students
	      System.out.println("------Records Creation--------" );
	      studentJDBCTemplate.create("Vivek", 22);
	      studentJDBCTemplate.create("Shiva", 99);
	      studentJDBCTemplate.create("Luffy", 18);
	      studentJDBCTemplate.create("Harshas", 23+23);
	      studentJDBCTemplate.create("Jeevan", 23);
	      studentJDBCTemplate.create("Santosh", 24);
	      
	      // get list of all students from database
	      System.out.println("\n------Student Tabale--------\n" );
	      List<Student> students = studentJDBCTemplate.listStudents();
	       
	      
	      System.out.println("ID       Name      Age \n");
	      // print each student details	  
	      for (Student record : students) {
	         System.out.print("  " + record.getId() );
	         System.out.print("    " + record.getName() );
	         System.out.println("        " + record.getAge());
	      }  
	   }
	}

