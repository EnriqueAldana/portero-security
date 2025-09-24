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
import com.portero.security.models.Permission;
import com.portero.security.models.Role;
import com.portero.security.models.RolePermission;
import com.portero.security.models.User;
import com.portero.security.services.PermissionService;
import com.portero.security.services.RolePermissionService;
import com.portero.security.services.RoleService;


@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/role_permissions")  // Ruta del end point o recurso
public class RolePermissionsController {
	
	@Autowired
	PermissionService permissionService;
	
	@Autowired
	RoleService roleService;
	
	@Autowired
	RolePermissionService rolePermissionService;
	
	@Autowired
	ApiResponse<RolePermission> apiResponse;
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<RolePermission> allRolePermissions(){
		System.out.print("Entrando en all role-permissions");
		return this.rolePermissionService.allRolesPermissions();
		
	}
	
	
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public ResponseEntity<ApiResponse<RolePermission>> create(@RequestBody RolePermission rolePermission) {

		
		Role theRole = this.roleService.show(rolePermission.getRole().get_id());
		Permission thePermission = this.permissionService.show(rolePermission.getPermission().get_id());
		RolePermission rolePermissionCreated= new RolePermission();
		
		if (theRole != null && thePermission !=null) {
			try {
				rolePermissionCreated=this.rolePermissionService.create(theRole, thePermission);
				apiResponse.setMessage("success");
				apiResponse.setData(rolePermissionCreated);
				apiResponse.setStatus("200");
				apiResponse.setMetadata(LocalDateTime.now());
			}catch(Exception e) {
				
				apiResponse.setMessage(e.getMessage());
				apiResponse.setData(rolePermission);
				apiResponse.setStatus("204");
				apiResponse.setMetadata(LocalDateTime.now());
				
			}
			return ResponseEntity.ok(apiResponse);
			
			
			
		}else {
			apiResponse.setMessage("error - The role or Permission is not exist on the system");
			apiResponse.setData(rolePermission);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
			return ResponseEntity.ok(apiResponse);
		}
		
			
		}
	
	@GetMapping("{id}")
	public Permission show(@PathVariable String id) {
		Permission currentPermission= this.permissionService.show(id);
		return currentPermission;
		
	}
	/*
	 * @ResponseStatus(HttpStatus.OK)
	 * 
	 * @PutMapping("update") public Permission update(@RequestBody Permission
	 * permission) {
	 * 
	 * return this.permissionService.update(permission);
	 * 
	 * }
	 */
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.permissionService.delete(id);
	}

}
