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
import com.portero.security.models.Goiter;
import com.portero.security.models.Role;
import com.portero.security.models.User;
import com.portero.security.services.RoleService;
import com.portero.security.services.UserService;

@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/roles")  // Ruta del end point o recurso
public class RolesController {
	
	@Autowired
	RoleService roleService;
	
	@Autowired
	ApiResponse<Role> apiResponse;
	
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<Role> allRoles(){
		System.out.print("Entrando en all Roles");
		return this.roleService.allRoles();
		
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public ResponseEntity<ApiResponse<Role>> create(@RequestBody Role role) {
		//user.setPassword(passwordEncoder.encode(user.getPassword()));
		Role roleCreated = new Role();
		
		try {
			roleCreated = roleService.create(role);
			apiResponse.setMessage("success");
			apiResponse.setData(roleCreated);
			apiResponse.setStatus("200");
			apiResponse.setMetadata(LocalDateTime.now());
			
		}catch(Exception e) {
			
			apiResponse.setMessage(e.getMessage());
			apiResponse.setData(role);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
		}
		return ResponseEntity.ok(apiResponse);
		
	}
	
	@GetMapping("{id}")
	public Role show(@PathVariable String id) {
		Role currentRole= this.roleService.show(id);
		return currentRole;
		
	}
	@ResponseStatus(HttpStatus.OK)
	@PutMapping("update")
	public Role update(@RequestBody Role role) {
		
		return this.roleService.update(role);
		
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.roleService.delete(id);
	}

}
