package com.example.login.UserDetails.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.login.UserDetails.model.UserModel;
import com.example.login.UserDetails.repository.UserRepository;


@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserController {

		@Autowired
		private UserRepository userrepo;
		
		@Autowired
		private RestTemplate restTemplate;
		
//--------------------------------------User-CRUD-----------------------------------------
		
		@PostMapping("/registeruser")
		public String adduser(@RequestBody UserModel user) {
			
			userrepo.save(user);
			return "User with Id: "+user.getId()+" have been Registered Successfully";
		}
		
		@GetMapping("/viewuserprofile/{id}")
		public Optional<UserModel> getuser(@PathVariable("id") String id){
			return userrepo.findById(id);
		}

		@GetMapping("/viewuser/{username}")
				
		public UserModel getUser(@PathVariable("username") String username){
			return userrepo.findByusername(username);
		}
		
//		@RequestMapping(value="/updateprofile/{id}", method=RequestMethod.PUT)
//		public String update(@PathVariable("id") String id, @RequestBody UserModel usermodel) {
//			userrepo.save(usermodel);
//			return "Updated";
//		}
	
		@DeleteMapping("/deleteprofile/{id}")
		public String delete(@PathVariable String id) {
			userrepo.deleteById(id);
			return "User with id "+id+" have been deleted";
		}
		
		//checking
		@GetMapping("/viewallusers")
		public List<UserModel>getuser(){
			return userrepo.findAll();
		}
		

		
	}