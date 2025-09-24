package com.portero.security.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.Goiter;
import com.portero.security.models.Role;
import com.portero.security.models.User;
import com.portero.security.models.UserGoiterRole;
import com.portero.security.repositories.GoiterRepository;
import com.portero.security.repositories.UserGoiterRoleRepository;
import com.portero.security.repositories.UserRepository;


@Service
public class UserGoiterRoleService {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	GoiterRepository goiterRepository;
	
	@Autowired
	UserGoiterRoleRepository userGoiterRoleRepository;
	
	
	public List<UserGoiterRole>allUserGoiterRole() {
		return userGoiterRoleRepository.findAll();
		
	}
	
	public UserGoiterRole create(User user,Goiter goiter, Role role) {
		
		UserGoiterRole userGoiterRole = new UserGoiterRole(user,goiter,role);
		
		return userGoiterRoleRepository.insert(userGoiterRole);
		
		
	}
	
	public UserGoiterRole show(String id) {
		UserGoiterRole currentUserGoiterRole = this.userGoiterRoleRepository.findById(id).orElse(null);
		return currentUserGoiterRole;
		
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
			this.userGoiterRoleRepository.deleteById(id);
	}
	
}
