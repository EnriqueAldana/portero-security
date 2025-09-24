package com.portero.security.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.Goiter;

import com.portero.security.models.User;
import com.portero.security.models.UserGoiter;
import com.portero.security.repositories.GoiterRepository;
import com.portero.security.repositories.UserGoiterRepository;
import com.portero.security.repositories.UserRepository;


@Service
public class UserGoiterService {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	GoiterRepository goiterRepository;
	
	@Autowired
	UserGoiterRepository userGoiterRepository;
	
	
	public List<UserGoiter>allUserGoiters() {
		return userGoiterRepository.findAll();
		
	}
	
	public UserGoiter create(User user,Goiter goiter) {
		
		UserGoiter userGoiter = new UserGoiter(user,goiter);
		
		return userGoiterRepository.insert(userGoiter);
		
		
	}
	
	public UserGoiter show(String id) {
		UserGoiter currentUserGoiter = this.userGoiterRepository.findById(id).orElse(null);
		return currentUserGoiter;
		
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
			this.userGoiterRepository.deleteById(id);
	}
	
}
