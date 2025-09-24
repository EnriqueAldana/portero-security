package com.portero.security.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.Permission;
import com.portero.security.models.Role;
import com.portero.security.models.RolePermission;
import com.portero.security.models.User;
import com.portero.security.repositories.PermissionRepository;
import com.portero.security.repositories.RolePermissionRepository;
import com.portero.security.repositories.RoleRepository;
import com.portero.security.repositories.UserRepository;


@Service
public class RolePermissionService {

	@Autowired
	RoleRepository roleRepository;
	
	@Autowired
	PermissionRepository permissionRepository;
	
	@Autowired
	RolePermissionRepository rolePermissionRepository;
	
	
	public List<RolePermission>allRolesPermissions() {
		return rolePermissionRepository.findAll();
		
	}
	
	public RolePermission create(Role role,Permission permission) {
		
		RolePermission rolePermission = new RolePermission(role,permission);
		
		return rolePermissionRepository.insert(rolePermission);
		
		
	}
	
	public Permission show(String id) {
		Permission currentPermission = this.permissionRepository.findById(id).orElse(null);
		return currentPermission;
		
	}
	
	/*   NO TIENE SENTIDO ACTUALIZAR
	 * public Permission update(Permission permission) { if(permission.get_id()!=
	 * null) { Permission currentPermission =
	 * this.permissionRepository.findById(permission.get_id()).orElse(null);
	 * 
	 * // Validamos si existe if (currentPermission!= null) { // Actualizar
	 * informacion currentPermission.setDescription(permission.getDescription());
	 * currentPermission.setMenu_item(permission.getMenu_item());
	 * currentPermission.setMethod(permission.getMethod());
	 * currentPermission.setName(permission.getName());
	 * currentPermission.setUrl(permission.getUrl()); return
	 * this.permissionRepository. save(currentPermission); }else { return
	 * permission; } }else { return permission; }
	 * 
	 * }
	 */
	
	public void delete(String id) {
			// Si no existe es ignorado
		if(id != null)
        	this.rolePermissionRepository.deleteById(id);
	}
	
}
