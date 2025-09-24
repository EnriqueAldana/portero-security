package com.portero.security.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
import lombok.Getter;

@Data   // Agrega los Getter and Setters
@Document()  // Un documento para MongoDB
@CompoundIndex(name = "idx_user_goiter_role", def = "{'user': 1, 'goiter': 1, 'role':1}", unique = true)
@Getter
public class UserGoiterRole {
	
	@Id
	private String _id;
	
	@DBRef
	@Indexed(unique = true)
	private User   user;
	@DBRef
	@Indexed(unique = true)
	private Goiter goiter;
	@DBRef
	@Indexed(unique = true)
	private Role   role;
	
	
	
	public UserGoiterRole() {
		
	}



	/**
	 * @param user
	 * @param goiter
	 * @param role
	 */
	public UserGoiterRole(User user, Goiter goiter, Role role) {
		this.user = user;
		this.goiter = goiter;
		this.role = role;
	}



	public User getUser() {
		return user;
	}



	public void setUser(User user) {
		this.user = user;
	}



	public Goiter getGoiter() {
		return goiter;
	}



	public void setGoiter(Goiter goiter) {
		this.goiter = goiter;
	}



	public Role getRole() {
		return role;
	}



	public void setRole(Role role) {
		this.role = role;
	}



	public String get_id() {
		return _id;
	}



	
	
	
	

}
