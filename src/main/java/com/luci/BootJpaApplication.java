package com.luci;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.luci.dao.StudentRepo;
import com.luci.entity.Student;

@SpringBootApplication
public class BootJpaApplication {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext ctx = SpringApplication.run(BootJpaApplication.class, args);
		StudentRepo object = ctx.getBean(StudentRepo.class);
		
	// CREATE--------------------------------------------------------------	
		Student std1 = new Student();
		std1.setId(1);
		std1.setName("VERONICA");
		std1.setCity("Los Angles");
		
		Student std2 = new Student();
		std2.setId(2);
		std2.setName("MONICA");
		std2.setCity("Las Vegas");
		
		Student std3 = new Student();
		std3.setId(3);
		std3.setName("Shruti");
		std3.setCity("India");
		
  //  READ---------------------------------------------------------------------------------------------------------------------------		
		List <Student> std = List.of(std1,std2,std3);
		object.saveAll(std);
		System.out.println("inserted succesfully");
		
 //  UPDATE---------------------------------------------------------------------------------------------------------------------------	
		  std3.setCity("San Diego");
	      object.save(std3);
	      System.out.println( "Updated");
	      
 // DELETE-----------------------------------------------------------------------------------------------------------------------------
	        object.delete(std2);
	        System.out.println("Deleted");  
		 
		 
	}

}
