package com.portero.security.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.portero.security.helpers.ApiResponse;
import com.portero.security.models.User;
import com.portero.security.services.UserService;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/users")  // Ruta del end point o recurso
public class UsersController {
	
	@Autowired
	UserService userService;
	
	@Autowired
	ApiResponse<User> apiResponse;
	
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<User> allUsers(){
		System.out.print("Entrando en all Users");
		return this.userService.allUsers();
		
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public ResponseEntity<ApiResponse<User>> create(@RequestBody User user) {
		//Ciframos el password con SHA256
		user.setPassword(this.convertSHA256(user.getPassword()));
		User userCreated= new User();
				
		try {
			userCreated= userService.create(user);
			apiResponse.setMessage("success");
			apiResponse.setData(userCreated);
			apiResponse.setStatus("200");
			apiResponse.setMetadata(LocalDateTime.now());
			
		}catch(Exception e) {
			apiResponse.setMessage(e.getMessage());
			apiResponse.setData(user);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
		}
		return ResponseEntity.ok(apiResponse);
		
		
	}
	
	@GetMapping("{id}")
	public User show(@PathVariable String id) {
		User currentUser= this.userService.show(id);
		return currentUser;
		
	}
	@ResponseStatus(HttpStatus.OK)
	@PutMapping("update")
	public User update(@RequestBody User user) {
		user.setPassword(this.convertSHA256(user.getPassword()));
		return this.userService.update(user);
		
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.userService.delete(id);
	}
	
	
	private String convertSHA256(String password) {
		
		MessageDigest md = null;
		
		try {
			 md = MessageDigest.getInstance("SHA-256");
			 
		}catch(NoSuchAlgorithmException e) {
			e.printStackTrace();
			return null;
		}
		
		byte[] hash= md.digest(password.getBytes());
		StringBuffer sb = new StringBuffer();
		for(byte b : hash) {
			sb.append(String.format("%02x", b));
		}
		return sb.toString();
	}

}
