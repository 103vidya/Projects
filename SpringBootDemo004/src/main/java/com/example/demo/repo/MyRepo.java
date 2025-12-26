package com.example.demo.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;
@Repository
public interface MyRepo extends JpaRepository<Employee, Integer>{
	// findAll ------------> Select * from EMployee ;
	// findById------------> select * from employee where id = ? 
	// save ---------------> insert into employee values(111,'Thanesh',25,50000,'Dev');
	// deleteAll ---------->  delete from employee;
	// deleteById----------> delete from employee where id = ? 
	// upsert--------------> insert / upate // update employee set salaery = ? where id = ? 
	// existByid 
	// etc....! so many ready made methids are avalible ? 
}
