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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.portero.security.helpers.ApiResponse;
import com.portero.security.models.Goiter;
import com.portero.security.models.User;
import com.portero.security.models.UserGoiter;
import com.portero.security.services.GoiterService;
import com.portero.security.services.UserGoiterService;
import com.portero.security.services.UserService;

@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/user_goiters")  // Ruta del end point o recurso
public class UserGoitersController {
	
	@Autowired
	GoiterService goiterService;
	
	@Autowired
	UserService userService;
	
	@Autowired
	UserGoiterService userGoiterService;
	
	@Autowired
	ApiResponse<UserGoiter> apiResponse;
	
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<UserGoiter> allUserGoiters(){
		System.out.print("Entrando en all User-Goiters");
		return this.userGoiterService.allUserGoiters();
		
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public ResponseEntity<ApiResponse<UserGoiter>> create(@RequestBody UserGoiter userGoiter) {
		
		Goiter currentGoiter = this.goiterService.show(userGoiter.getGoiter().get_id());
		User   currentUser = this.userService.show(userGoiter.getUser().get_id());
		
		UserGoiter userGoiterCreated = new UserGoiter();
		
		if (currentGoiter != null && currentUser != null ) {
			
			try {
				userGoiterCreated = this.userGoiterService.create(currentUser, currentGoiter);
				apiResponse.setMessage("success");
				apiResponse.setData(userGoiterCreated);
				apiResponse.setStatus("200");
				apiResponse.setMetadata(LocalDateTime.now());
				
			}catch(Exception e) {
				
				apiResponse.setMessage(e.getMessage());
				apiResponse.setData(userGoiter);
				apiResponse.setStatus("204");
				apiResponse.setMetadata(LocalDateTime.now());
			}
			return ResponseEntity.ok(apiResponse);
			
			
			
		}else {
			apiResponse.setMessage("error - The User or Goiter is not exist in the system");
			apiResponse.setData(userGoiter);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
			return ResponseEntity.ok(apiResponse);
		}
	
		
		
	}
	
	@GetMapping("{id}")
	public UserGoiter show(@PathVariable String id) {
		UserGoiter currentUserGoiter= this.userGoiterService.show(id);
		return currentUserGoiter;
		
	}
	
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.userGoiterService.delete(id);
	}

}
