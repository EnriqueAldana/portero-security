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
import com.portero.security.models.User;
import com.portero.security.services.GoiterService;

@CrossOrigin   // Permite conexion desde diferentes servidores
@RestController  // API REST
@RequestMapping("/goiters")  // Ruta del end point o recurso
public class GoitersController {
	
	@Autowired
	GoiterService goiterService;
	
	@Autowired
	ApiResponse<Goiter> apiResponse;
	
	/*
	 * @Autowired(required=false) private PasswordEncoder passwordEncoder;
	 */
	
	@GetMapping("/all")
	public List<Goiter> allGoiter(){
		System.out.print("Entrando en all Goiters");
		return this.goiterService.allGoiters();
		
	}
	
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("create")
	public ResponseEntity<ApiResponse<Goiter>> create(@RequestBody Goiter goiter) {
		
		Goiter goiterCreated = new Goiter();
				
		try {
			goiterCreated = goiterService.create(goiter);
			apiResponse.setMessage("success");
			apiResponse.setData(goiterCreated);
			apiResponse.setStatus("200");
			apiResponse.setMetadata(LocalDateTime.now());
			
		}catch(Exception e) {
			
			apiResponse.setMessage(e.getMessage());
			apiResponse.setData(goiter);
			apiResponse.setStatus("204");
			apiResponse.setMetadata(LocalDateTime.now());
		}
		return ResponseEntity.ok(apiResponse);
	
	}
	
	@GetMapping("{id}")
	public Goiter show(@PathVariable String id) {
		Goiter currentGoiter= this.goiterService.show(id);
		return currentGoiter;
		
	}
	@ResponseStatus(HttpStatus.OK)
	@PutMapping("update")
	public Goiter update(@RequestBody Goiter goiter) {
		
		return this.goiterService.update(goiter);
		
	}
	
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("{id}")
	public void delete (@PathVariable String id) {
		
		this.goiterService.delete(id);
	}

}
