package com.example.demo;

import java.util.Arrays;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@SpringBootApplication
public class Application {
	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
//		StudentRepository studentrepo = context.getBean(StudentRepository.class);
		ProductRepository productrepo = context.getBean(ProductRepository.class);
		Product p = new Product();
		
//		p.setProductName("cover");
//		p.setProductPrice(120.23);
		
		p.setProductName("speaker");
		p.setProductPrice(999.20);
		
		p.setProductName("charger");
		p.setProductPrice(230.40);
		
		productrepo.save(p);
		System.out.println("Record inserted...");
		
		
		
		
		
		
		
		
		//performing soft delete
//		Student std = studentrepo.findById(107).get();
//		std.setActiveSW("N");
//		studentrepo.save(std);
		
//		//insert a record using custom SQL Query
//		studentrepo.insertStudent(106, "Barsha", 143l, "female");
//		System.out.println("inserted sucessfully");
		
		//update a record using customQuery
//		studentrepo.updateStudent(105, "female");
//		System.out.println("update sucessfully");
		
		//delete a record using custom query
//		studentrepo.deleteStudent(106);
//		System.out.println("Record deleted ...");
		
		//query by Example, retrieve the record based on gender, rank or we can say based on given entity value
//		Student s = new Student();
//		s.setGender("male"); 
//		s.setRank(100l);
//		Example<Student> example = Example.of(s);
//		List<Student> students = studentrepo.findAll(example); 
//		students.forEach(System.out::println);
		
		//sorting record based on the student name
//		List<Student> students = studentrepo.findAll(Sort.by("name"));
//		students.forEach(System.out::println);
		
		//creating pagination through user input
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the page number");
//		int pageNo=sc.nextInt();
//		int pageSize=3;
//		PageRequest page = PageRequest.of(pageNo-1, pageSize);
//		Page<Student> find = studentrepo.findAll(page);
//		List<Student> students = find.getContent();
//		students.forEach(System.out::println);
//		sc.close();
		
		//delete all records in db
//		studentrepo.deleteAll();
//		System.out.println("all records are deleted");
		
		//retrieve student data by using custom HQL query
//		List<Student> data = studentrepo.getAllData();
//		data.forEach(System.out::println);
		
		//retrieve student data by using custom sql query
//		List<Student> data = studentrepo.getStudentData();
//		data.forEach(System.out::println);
		
		//using findByxxx method to retrieve mix primary key columns
//		List<Student> nameWithRank = studentrepo.findByNameAndRankGreaterThanEqual("sachin", 432353l);
//		nameWithRank.forEach(System.out::println);
		
		//using findByxxx method to retrieve a non primary key like whose rank greaterthan some value
//		List<Student> studentRank = studentrepo.findByRankGreaterThan(7624326l);
//		studentRank.forEach(System.out::println);
		
		//using findByxxx method to retrieve a non primary key like name
//		List<Student> viratName = studentrepo.findByName("rohit");
//		viratName.forEach(System.out::println); 
		
		//insert multiple records in db thruogh constructor injection
//		Student s1 = new Student(101, "Sonu", 100l, "male");
//		Student s2 = new Student(102, "Sima", 60l, "female");
//		Student s3 = new Student(103, "Banty", 40l, "male");
//		Student s4 = new Student(104, "Tatini", 50l, "female");
//		Student s5 = new Student(105, "Anil", 20l, "male");
//		Student s6 = new Student(106, "Barsha", 30l, "female");
//		List<Student> student = Arrays.asList(s1, s2, s3, s4, s5, s6);
//		studentrepo.saveAll(student);
//		System.out.println("All records are inserted sucessfully");
		
		//insert single record in db table through setter injection
//		Student s = new Student();
//		s.setId(129);
//		s.setName("subham");
//		s.setRank(236102214l);
//		studentrepo.save(s);
//		System.out.println("record inserted sucessfully....."); 
		
		//retrive single record frpm db
//		Optional<Student> optional = studentrepo.findById(121);
//		if(optional.isPresent()) {
//			System.out.println(optional.get());
//		}
		
		//retrieve all the record from db
//		Iterable<Student> findall = studentrepo.findAll();
//		findall.forEach(System.out::println);
		
		//delete a record from db
//		if(studentrepo.existsById(1243)) {
//			studentrepo.deleteById(1243);
//			System.out.println("Record delete sucessfuly...");
//		}
//		else {
//			System.out.println("Record not found");
//		}
		
		//count the records from db table
//		long count = studentrepo.count();
//		System.out.println("records count : "+ count);
	}

}
