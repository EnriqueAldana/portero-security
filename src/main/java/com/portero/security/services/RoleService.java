package com.portero.security.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.Role;

import com.portero.security.repositories.RoleRepository;



@Service
public class RoleService {

	@Autowired
	RoleRepository roleRepository;
	
	public List<Role>allRoles() {
		return roleRepository.findAll();
		
	}
	
	public Role create(Role role) {
		return roleRepository.insert(role);
		
	}
	
	public Role show(String id) {
		Role currentRole = this.roleRepository.findById(id).orElse(null);
		return currentRole;
		
	}
	
	public Role update(Role role) {
		if(role.get_id()!= null) {
			Role currentRole = this.roleRepository.findById(role.get_id()).orElse(null);
		
				// Validamos si existe
		        if (currentRole!= null) {
		        	// Actualizar informacion
		        	currentRole.setDescription(role.getDescription());
		        	currentRole.setName(role.getName());
		        	
		        	return this.roleRepository. save(currentRole);
		        }else {
		        	return role;
		        }
		}else {
			return role;
		}
		
	}
	
	public void delete(String id) {
			// Si no existe es ignorado
		if(id != null)
        	this.roleRepository.deleteById(id);
	}
	
}
