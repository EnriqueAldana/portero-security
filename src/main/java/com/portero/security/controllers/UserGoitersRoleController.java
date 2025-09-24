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
import com.portero.security.models.Role;
import com.portero.security.models.User;

import com.portero.security.models.UserGoiterRole;
import com.portero.security.services.GoiterService;
import com.portero.security.services.RoleService;
import com.portero.security.services.UserGoiterRoleService;
import com.portero.security.services.UserService;

@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/user_goiter_role")  // Ruta del end point o recurso
public class UserGoitersRoleController {
	
	@Autowired
	GoiterService goiterService;
	
	@Autowired
	UserService userService;
	@Autowired
	RoleService roleService;
	
	@Autowired
	UserGoiterRoleService userGoiterRoleService;
	
	@Autowired
	ApiResponse<UserGoiterRole> apiResponse;
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<UserGoiterRole> allUserGoiterRole(){
		System.out.print("Entrando en all User-Goiter-Role");
		return this.userGoiterRoleService.allUserGoiterRole();
		
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public ResponseEntity<ApiResponse<UserGoiterRole>> create(@RequestBody UserGoiterRole userGoiterRole) {
		
		Goiter currentGoiter = this.goiterService.show(userGoiterRole.getGoiter().get_id());
		User   currentUser = this.userService.show(userGoiterRole.getUser().get_id());
		Role   currentRole = this.roleService.show(userGoiterRole.getRole().get_id());
		UserGoiterRole userGoiterRoleCreate= new UserGoiterRole(currentUser,currentGoiter,currentRole);
		if (currentGoiter != null && currentUser != null && currentRole != null) {
			try {
				userGoiterRoleCreate=this.userGoiterRoleService.create(currentUser, currentGoiter, currentRole);
				apiResponse.setMessage("success");
				apiResponse.setData(userGoiterRoleCreate);
				apiResponse.setStatus("200");
				apiResponse.setMetadata(LocalDateTime.now());
			}catch(Exception e) {
				apiResponse.setMessage(e.getMessage());
				apiResponse.setData(userGoiterRoleCreate);
				apiResponse.setStatus("204");
				apiResponse.setMetadata(LocalDateTime.now());
				
			}
			return ResponseEntity.ok(apiResponse);
			//return this.userGoiterRoleService.create(currentUser, currentGoiter, currentRole);
		}else {
			apiResponse.setMessage("error - The User or Goiter or Role is not exist on the system.");
			apiResponse.setData(userGoiterRoleCreate);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
			return ResponseEntity.ok(apiResponse);
		}
		
		
	}
	
	@GetMapping("{id}")
	public UserGoiterRole show(@PathVariable String id) {
		UserGoiterRole currentUserGoiterRole= this.userGoiterRoleService.show(id);
		return currentUserGoiterRole;
		
	}
	
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.userGoiterRoleService.delete(id);
	}

}
