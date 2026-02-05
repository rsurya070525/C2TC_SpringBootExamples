//package com.example.demo.controller;
//
//import java.util.Arrays;
//
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.demo.model.User;
////import com.sun.tools.javac.util.List;
//import java.util.*;
//
//@RestController
//@RequestMapping
//public class controllerClass {
//
////	@GetMapping
////	public String getUser()
////	{
////		return "Surya - Hello World ra dei" ;	
////	}
//	
//	@GetMapping 
//	public List<User> getUser()
//{
//		return Arrays.asList(new User(1l, "Surya", "rsurya070525@gmail.com"), new User(2L, "Aswin", "aswin45@gmail.com"));
//}
//}

package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.userEntity;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;

//import com.sun.tools.javac.util.List;
import java.util.*;

@RestController
@RequestMapping
public class controllerClass {

	@Autowired
	private UserRepository userRepository;
	
	@GetMapping 
	public List<userEntity> getUser() {
		return userRepository.findAll();
		
		}
	
	@PostMapping
	public userEntity createUser(@RequestBody userEntity user) {
		return userRepository.save(user);
	}
	
//	@GetMapping("/{id}")
//	public Optional<userEntity> getUserById(@PathVariable Long id){
//		return userRepository.findById(id);
//	 
	
	@GetMapping("/{id}")
	public Optional<userEntity> getUserById(@PathVariable Long id){
		return Optional.of(userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found"))) ;
	}
	
	@PutMapping("/{id}")
	public userEntity updateUser (@PathVariable Long id, @RequestBody userEntity user) {
		userEntity userData = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No Such User"));
		userData.setEmail(user.getEmail());
		userData.setName(user.getName());
		return userRepository.save(userData);
	}
	
}

