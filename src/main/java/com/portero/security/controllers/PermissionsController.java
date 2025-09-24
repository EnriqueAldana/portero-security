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
import com.portero.security.models.Permission;
import com.portero.security.models.User;
import com.portero.security.services.PermissionService;
import com.portero.security.services.UserService;

@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/permissions")  // Ruta del end point o recurso
public class PermissionsController {
	
	@Autowired
	PermissionService permissionService;
	
	
	@Autowired
	ApiResponse<Permission> apiResponse;
	
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<Permission> allPermissions(){
		System.out.print("Entrando en all permissions");
		return this.permissionService.allPermissions();
		
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public  ResponseEntity<ApiResponse<Permission>> create(@RequestBody Permission permission) {
		
		
		Permission permissionCreated= new Permission();
		
		try {
			permissionCreated= permissionService.create(permission);
			apiResponse.setMessage("success");
			apiResponse.setData(permissionCreated);
			apiResponse.setStatus("200");
			apiResponse.setMetadata(LocalDateTime.now());
			
		}catch(Exception e) {
			apiResponse.setMessage(e.getMessage());
			apiResponse.setData(permission);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
		}
		return ResponseEntity.ok(apiResponse);
		
	}
	
	@GetMapping("{id}")
	public Permission show(@PathVariable String id) {
		Permission currentPermission= this.permissionService.show(id);
		return currentPermission;
		
	}
	@ResponseStatus(HttpStatus.OK)
	@PutMapping("update")
	public Permission update(@RequestBody Permission permission) {
		
		return this.permissionService.update(permission);
		
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.permissionService.delete(id);
	}

}
