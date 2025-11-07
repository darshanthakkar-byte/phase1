package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Students, Long>{
//contract, connect Students Class with JPA
//JPA Has methods for crud like findAll() etc
//Retrival for Students become possible by using these methods of JPA - just create object of this interface
}
