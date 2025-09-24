package com.portero.security.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.Permission;
import com.portero.security.models.User;
import com.portero.security.repositories.PermissionRepository;
import com.portero.security.repositories.UserRepository;


@Service
public class PermissionService {

	@Autowired
	PermissionRepository permissionRepository;
	
	public List<Permission>allPermissions() {
		return permissionRepository.findAll();
		
	}
	
	public Permission create(Permission permission) {
		return permissionRepository.insert(permission);
		
	}
	
	public Permission show(String id) {
		Permission currentPermission = this.permissionRepository.findById(id).orElse(null);
		return currentPermission;
		
	}
	
	public Permission update(Permission permission) {
		if(permission.get_id()!= null) {
					Permission currentPermission = this.permissionRepository.findById(permission.get_id()).orElse(null);
		
				// Validamos si existe
		        if (currentPermission!= null) {
		        	// Actualizar informacion
		        	currentPermission.setDescription(permission.getDescription());
		        	currentPermission.setMenu_item(permission.getMenu_item());
		        	currentPermission.setMethod(permission.getMethod());
		        	currentPermission.setName(permission.getName());
		        	currentPermission.setUrl(permission.getUrl());
		        	return this.permissionRepository. save(currentPermission);
		        }else {
		        	return permission;
		        }
		}else {
			return permission;
		}
		
	}
	
	public void delete(String id) {
			// Si no existe es ignorado
		if(id != null)
        	this.permissionRepository.deleteById(id);
	}
	
}
