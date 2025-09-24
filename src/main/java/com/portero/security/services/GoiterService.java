package com.portero.security.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.portero.security.models.Goiter;

import com.portero.security.repositories.GoiterRepository;



@Service
public class GoiterService {

	@Autowired
	GoiterRepository goiterRepository;
	
	public List<Goiter> allGoiters() {
		return goiterRepository.findAll();
		
	}
	
	public Goiter create(Goiter goiter) {
		return goiterRepository.insert(goiter);
		
	}
	
	public Goiter show(String id) {
		Goiter currentGoiter = this.goiterRepository.findById(id).orElse(null);
		return currentGoiter;
		
	}
	
	public Goiter update(Goiter goiter) {
		if(goiter.get_id()!= null) {
					Goiter currentGoiter = this.goiterRepository.findById(goiter.get_id()).orElse(null);
		
				// Validamos si existe
		        if (currentGoiter!= null) {
		        	// Actualizar informacion
		        	currentGoiter.setAddress(goiter.getAddress());
		        	currentGoiter.setDescription(goiter.getDescription());
		        	currentGoiter.setName(goiter.getName());
		        	return this.goiterRepository. save(currentGoiter);
		        }else {
		        	return goiter;
		        }
		}else {
			return goiter;
		}
		
	}
	
	public void delete(String id) {
			// Si no existe es ignorado
		if(id != null)
        	this.goiterRepository.deleteById(id);
	}
	
}
