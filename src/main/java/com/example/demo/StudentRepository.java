package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	//using custom query to insert a record
//	@Query(value="insert into student_tbl(std_id, std_name, std_rank, std_gender) values(:id, :name, :rank, :gender)", nativeQuery=true)
//	@Modifying
//	@Transactional
//	public void insertStudent(Integer id, String name, Long rank, String gender);
	
	//using custom query to update a record
//	@Query("update Student set gender = :gd where id = :sid")
//	@Modifying
//	@Transactional
//	public void updateStudent(Integer sid, String gd);
	
	//using custom query to delete a record
//	@Query("delete from Student where id = :sid")
//	@Modifying
//	@Transactional
//	public void deleteStudent(Integer sid);
	
//	public List<Student> findByName(String name);
//	public List<Student> findByRankGreaterThan(long rank);
//	public List<Student> findByNameAndRankGreaterThanEqual(String name, Long rank);
	
	//custom HQL query
//	@Query("from Student")
//	public List<Student> getAllData();
	
	//custom native SQL query
//	@Query(value="select * from student_tbl", nativeQuery=true)
//	public List<Student> getStudentData();
}
