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
@Getter
@CompoundIndex(name = "idx_user_goiter", def = "{'user': 1, 'goiter': 1}", unique = true)
public class UserGoiter {
	
	@Id
	private String _id;
	
	@DBRef
	@Indexed(unique = true)
	private User   user;
	@DBRef
	@Indexed(unique = true)
	private Goiter goiter;
	
	
	
	public UserGoiter() {
		
	}



	/**
	 * @param user
	 * @param goiter
	 */
	public UserGoiter(User user, Goiter goiter) {
		this.user = user;
		this.goiter = goiter;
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



	public String get_id() {
		return _id;
	}
	
	
	
	

}
