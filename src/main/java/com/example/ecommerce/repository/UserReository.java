package com.example.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Userentity;


public interface UserReository extends JpaRepository<Userentity,Long>{
	
	@EntityGraph(attributePaths = {"role"})
	Optional<Userentity> findByEmail(String email);
	
	

}
