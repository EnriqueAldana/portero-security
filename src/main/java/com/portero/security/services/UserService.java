package com.portero.security.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.User;
import com.portero.security.repositories.UserRepository;


@Service
public class UserService {

	@Autowired
	UserRepository userRepository;
	
	public List<User>allUsers() {
		return userRepository.findAll();
		
	}
	
	public User create(User user) {
		return userRepository.insert(user);
		
	}
	
	public User show(String id) {
		User currentUser = this.userRepository.findById(id).orElse(null);
		return currentUser;
		
	}
	
	public User update(User user) {
		if(user.get_id()!= null) {
					User currentUser = this.userRepository.findById(user.get_id()).orElse(null);
		
				// Validamos si existe
		        if (currentUser!= null) {
		        	// Actualizar informacion
		        	currentUser.setEmail(user.getEmail());
		        	currentUser.setLastName(user.getLastName());
		        	currentUser.setMobile_phone(user.getMobile_phone());
		        	currentUser.setName(user.getName());
		        	currentUser.setPassword(user.getPassword());
		        	return this.userRepository. save(currentUser);
		        }else {
		        	return user;
		        }
		}else {
			return user;
		}
		
	}
	
	public void delete(String id) {
			// Si no existe es ignorado
		if(id != null)
        	this.userRepository.deleteById(id);
	}
	
}
