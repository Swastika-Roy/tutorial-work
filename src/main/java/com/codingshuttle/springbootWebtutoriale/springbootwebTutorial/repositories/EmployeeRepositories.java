package com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.repositories;

import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
 public interface EmployeeRepositories extends JpaRepository<EmployeeEntity,Long> {


}
