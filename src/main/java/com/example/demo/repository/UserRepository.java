package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.userEntity;

public interface UserRepository extends JpaRepository<userEntity, Long> {
	

}
